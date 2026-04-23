const API = "/api/albaranes";

let deleteTargetId = null;

/* ================= AUTH ================= */
function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Authorization": "Bearer " + getToken(),
    "Content-Type": "application/json"
  };
}

/* ================= INIT ================= */
window.onload = () => {
  cargarAlbaranes();
  initConfirmModal();
};

/* ================= LISTAR ================= */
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
            <td>
              <button onclick="ver(${a.id})">👁</button>
              <button onclick="editar(${a.id})">✏️</button>
              <button onclick="eliminar(${a.id})">🗑️</button>
            </td>
          </tr>
        `;
      });
    })
    .catch(() => showToast("Error cargando albaranes", "error"));
}

/* ================= ACCIONES ================= */
function ver(id) {
  window.location.href = "/albaranform.html?id=" + id + "&view=true";
}

function editar(id) {
  window.location.href = "/albaranform.html?id=" + id;
}

/* ================= DELETE (abre modal) ================= */
function eliminar(id) {

  deleteTargetId = id;

  document.getElementById("confirm-text").innerText =
    `¿Eliminar albarán ${id}?`;

  document.getElementById("confirm-container").style.display = "flex";
}

/* ================= CONFIRM MODAL ================= */
function initConfirmModal() {

  const modal = document.getElementById("confirm-container");
  const yes = document.getElementById("confirm-yes");
  const no = document.getElementById("confirm-no");

  yes.addEventListener("click", () => {

    if (!deleteTargetId) return;

    fetch(`${API}/${deleteTargetId}`, {
      method: "DELETE",
      headers: headers()
    })
    .then(r => {
      if (!r.ok) throw new Error();

      showToast("Albarán eliminado", "success");

      modal.style.display = "none";
      deleteTargetId = null;

      cargarAlbaranes();
    })
    .catch(() => showToast("Error eliminando", "error"));
  });

  no.addEventListener("click", () => {
    modal.style.display = "none";
    deleteTargetId = null;
  });

  // cerrar click fuera
  modal.addEventListener("click", (e) => {
    if (e.target === modal) {
      modal.style.display = "none";
      deleteTargetId = null;
    }
  });
}

/* ================= TOASTS ================= */
function showToast(message, type = "success") {

  const container = document.getElementById("toast-container");

  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.innerText = message;

  container.appendChild(toast);

  setTimeout(() => toast.remove(), 3000);
}

/* ================= FECHA ================= */
function formatearFecha(f) {
  if (!f) return "-";
  return new Date(f).toLocaleDateString("es-ES");
}