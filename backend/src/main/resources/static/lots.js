const API = "/api/lots";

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

/* ================= INIT ================= */
window.onload = cargarLots;

function cargarLots() {

  fetch(API, { headers: headers() })
    .then(r => r.json())
    .then(data => {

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

  // 🔒 BLOQUEADO SI ACABADO
  if (l.estat === "ACABADO") {
    return `<span class="badge acabado">ACABADO</span>`;
  }

  return `
    <select onchange="intentarCambioEstado(${l.loteId}, this.value, this)">
      <option value="ABIERTO" ${l.estat==="ABIERTO"?"selected":""}>ABIERTO</option>
      <option value="DISPONIBLE" ${l.estat==="DISPONIBLE"?"selected":""}>DISPONIBLE</option>
      <option value="ACABADO">ACABADO</option>
    </select>
  `;
}

/* ================= CHANGE STATE ================= */
function intentarCambioEstado(id, nuevoEstado, selectEl) {

  // 🔥 si no es ACABADO → directo
  if (nuevoEstado !== "ACABADO") {
    cambiarEstado(id, nuevoEstado);
    return;
  }

  // ⚠️ ACABADO → confirmación
  pendingChange = { id, nuevoEstado, selectEl };
  abrirConfirmEstado();
}

function cambiarEstado(id, estat) {

  fetch(`/api/lots/${id}/estat?estat=${estat}`, {
    method: "PATCH",
    headers: headers()
  })
  .then(r => {
    if (!r.ok) throw new Error();

    showToast("Estado actualizado");
    cargarLots();
  })
  .catch(() => showToast("Error cambiando estado", "error"));
}

/* ================= MODAL ================= */
function abrirConfirmEstado() {
  document.getElementById("confirmEstado").style.display = "flex";

  document.getElementById("confirmEstadoYes").onclick = confirmarEstado;
  document.getElementById("confirmEstadoNo").onclick = cancelarEstado;
}

function confirmarEstado() {

  document.getElementById("confirmEstado").style.display = "none";

  if (!pendingChange) return;

  cambiarEstado(pendingChange.id, pendingChange.nuevoEstado);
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