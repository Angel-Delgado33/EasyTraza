const API = "/api/albaranes";

function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Authorization": "Bearer " + getToken(),
    "Content-Type": "application/json"
  };
}

/* ================= TOASTS ================= */
function showToast(msg, type = "success") {
  const c = document.getElementById("toast-container");

  const t = document.createElement("div");
  t.className = `toast ${type}`;
  t.innerText = msg;

  c.appendChild(t);
  setTimeout(() => t.remove(), 3000);
}

/* ================= INIT ================= */
window.onload = cargarAlbaranes;

function cargarAlbaranes() {

  fetch(API, { headers: headers() })
    .then(r => r.json())
    .then(data => {

      const tbody = document.getElementById("tablaAlbaranes");
      tbody.innerHTML = "";

      data.forEach(a => {

        tbody.innerHTML += `
          <tr>
            <td>${a.id}</td>
            <td>${a.numeroAlbara ?? "-"}</td>
            <td>${formatearFecha(a.dataEntrada)}</td>
            <td>${a.creatPerNom ?? "-"}</td>
            <td>
              <button onclick="ver(${a.id})">👁</button>
              <button onclick="editar(${a.id})">✏️</button>
              <button onclick="confirmarEliminar(${a.id})">🗑</button>
            </td>
          </tr>
        `;
      });
    })
    .catch(() => showToast("Error cargando albaranes", "error"));
}

function ver(id) {
  window.location.href = "/albaranform.html?id=" + id + "&view=true";
}

function editar(id) {
  window.location.href = "/albaranform.html?id=" + id;
}

/* ================= CONFIRM DELETE ================= */
let deleteId = null;

function confirmarEliminar(id) {
  deleteId = id;

  const modal = document.getElementById("confirmModal");
  modal.style.display = "flex";

  document.getElementById("confirmYes").onclick = eliminar;
  document.getElementById("confirmNo").onclick = cerrarModal;
}

function cerrarModal() {
  document.getElementById("confirmModal").style.display = "none";
  deleteId = null;
}

function eliminar() {

  fetch(`${API}/${deleteId}`, {
    method: "DELETE",
    headers: headers()
  })
    .then(r => {
      if (!r.ok) throw new Error();

      showToast("Eliminado correctamente", "success");
      cerrarModal();
      cargarAlbaranes();
    })
    .catch(() => showToast("Error eliminando", "error"));
}

function formatearFecha(f) {
  if (!f) return "-";
  return new Date(f).toLocaleDateString("es-ES");
}