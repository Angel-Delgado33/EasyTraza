const API = "/api/lots";

/* ================= TOKEN ================= */
function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Authorization": "Bearer " + getToken(),
    "Content-Type": "application/json"
  };
}

/* ================= STATE ================= */
let pendingChange = null;
let lotsCache = [];

/* ================= INIT ================= */
window.onload = cargarLots;

/* ================= LOAD ================= */
function cargarLots() {

  fetch(API, { headers: headers() })
    .then(r => r.json())
    .then(data => {

      lotsCache = data;

      const tbody = document.getElementById("tablaLots");
      tbody.innerHTML = "";

      data.forEach(l => {

        tbody.innerHTML += `
          <tr>
            <td>${l.loteCodigo}</td>
            <td>${l.materiaPrimaNombre}</td>
            <td>${l.quantitat}</td>
            <td>${l.dataConsumPreferent ?? "-"}</td>

            <td>
              ${renderEstado(l)}
            </td>

            <td>
              <button onclick="verAlbara(${l.albaraId})">
                Ver albarán
              </button>
            </td>
          </tr>
        `;
      });
    })
    .catch(() => showToast("Error cargando lotes", "error"));
}

/* ================= ESTADO UI ================= */
function renderEstado(l) {

  if (l.estat === "ACABADO") {
    return `<span class="badge acabado">ACABADO</span>`;
  }

  return `
    <select onchange="intentarCambioEstado(${l.loteId}, '${l.materiaPrimaId}', this.value)">
      <option value="ABIERTO" ${l.estat==="ABIERTO"?"selected":""}>ABIERTO</option>
      <option value="DISPONIBLE" ${l.estat==="DISPONIBLE"?"selected":""}>DISPONIBLE</option>
      <option value="ACABADO">ACABADO</option>
    </select>
  `;
}

/* ================= CAMBIO ESTADO ================= */
function intentarCambioEstado(id, materiaId, nuevoEstado) {

  // 🔒 ACABADO → confirmación
  if (nuevoEstado === "ACABADO") {
    pendingChange = {
      id: id,
      estat: nuevoEstado
    };

    abrirConfirmEstado("¿Marcar lote como ACABADO?");
    return;
  }

  // 🔥 ABIERTO → comprobar si ya hay uno abierto
  if (nuevoEstado === "ABIERTO") {

    const loteAbierto = lotsCache.find(l =>
      l.materiaPrimaId == materiaId &&
      l.estat === "ABIERTO" &&
      l.loteId !== id
    );

    if (loteAbierto) {

      pendingChange = {
        id: id,
        estat: nuevoEstado
      };

      abrirConfirmEstado(
        "Ya hay un lote ABIERTO para esta materia.\n¿Quieres cerrar el anterior automáticamente?"
      );

      return;
    }
  }

  // ✔ sin conflicto
  cambiarEstado(id, nuevoEstado);
}

/* ================= CAMBIO REAL ================= */
function cambiarEstado(id, estat, forzar = false) {

  console.log("CAMBIO:", id, estat, forzar);

  fetch(`${API}/${id}/estat?estat=${estat}&forzar=${forzar}`, {
    method: "PATCH",
    headers: headers()
  })
  .then(async r => {

    if (!r.ok) {
      const text = await r.text();

      if (text.includes("YA_HAY_LOTE_ABIERTO")) {

        pendingChange = {
          id: id,
          estat: estat
        };

        abrirConfirmEstado(
          "Ya hay un lote abierto.\n¿Quieres cerrarlo automáticamente?"
        );

        return;
      }

      throw new Error();
    }

    showToast("Estado actualizado");
    cargarLots();
  })
  .catch(() => showToast("Error cambiando estado", "error"));
}

/* ================= MODAL ================= */
function abrirConfirmEstado(texto) {

  const modal = document.getElementById("confirmEstado");
  const textEl = document.getElementById("confirmEstadoText");

  if (textEl) {
    textEl.innerText = texto;
  }

  modal.style.display = "flex";

  document.getElementById("confirmEstadoYes").onclick = confirmarEstado;
  document.getElementById("confirmEstadoNo").onclick = cancelarEstado;
}

function confirmarEstado() {

  document.getElementById("confirmEstado").style.display = "none";

  if (!pendingChange) return;

  cambiarEstado(
    pendingChange.id,
    pendingChange.estat,   // 🔥 ahora SIEMPRE existe
    true
  );

  pendingChange = null;
}

function cancelarEstado() {

  document.getElementById("confirmEstado").style.display = "none";
  pendingChange = null;

  cargarLots(); // 🔁 revertir UI
}

/* ================= ALBARÁN ================= */
function verAlbara(id) {
  window.location.href = `/albaranform.html?id=${id}&view=true`;
}

/* ================= TOAST ================= */
function showToast(msg, type = "success") {

  const c = document.getElementById("toast-container");

  const t = document.createElement("div");
  t.className = `toast ${type}`;
  t.innerText = msg;

  c.appendChild(t);
  setTimeout(() => t.remove(), 3000);
}