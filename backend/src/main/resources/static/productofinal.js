const API = "/api/productos-finales";

let productosOriginal = [];
let editingId = null;
let deleteTargetId = null;
const user = JSON.parse(localStorage.getItem("usuario"));

if (!user || user.rol !== "ADMIN") {
  window.location.href = "/sinpermiso.html";
}
/* =========================
   TOASTS
========================= */
function showToast(message, type = "success") {
  const container = document.getElementById("toast-container");

  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.innerText = message;

  container.appendChild(toast);

  setTimeout(() => toast.remove(), 3000);
}

/* =========================
   TOKEN
========================= */
function getToken() {
  return localStorage.getItem("token");
}

function authHeaders() {
  return {
    "Content-Type": "application/json",
    "Authorization": "Bearer " + getToken()
  };
}

/* =========================
   LOAD
========================= */
async function loadProductos() {
  const res = await fetch(API, { headers: authHeaders() });

  if (!res.ok) {
    showToast("Error cargando productos", "error");
    return;
  }

  productosOriginal = await res.json();
  renderTable(productosOriginal);
}

/* =========================
   RENDER
========================= */
function renderTable(data) {
  const tbody = document.getElementById("tablaProductos");
  tbody.innerHTML = "";

  data.forEach(p => {
    tbody.innerHTML += `
      <tr>
        <td>${p.nombre}</td>
        <td>${p.descripcion || ""}</td>
        <td>
          <button onclick="editProducto(${p.id})">✏️</button>
          <button onclick="openDeleteModal(${p.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* =========================
   MODAL BASIC
========================= */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";

  document.getElementById("nombre").value = "";
  document.getElementById("descripcion").value = "";
  document.getElementById("errorNombre").textContent = "";
  document.getElementById("errorGeneral").textContent = "";

  editingId = null;
}

/* =========================
   EDIT
========================= */
function editProducto(id) {
  const p = productosOriginal.find(x => x.id === id);
  if (!p) return;

  document.getElementById("nombre").value = p.nombre;
  document.getElementById("descripcion").value = p.descripcion || "";

  editingId = id;
  openModal();
}

/* =========================
   SAVE
========================= */
async function saveProducto() {

  const nombre = document.getElementById("nombre").value.trim();
  const descripcion = document.getElementById("descripcion").value.trim();

  const errorNombre = document.getElementById("errorNombre");
  const errorGeneral = document.getElementById("errorGeneral");

  errorNombre.textContent = "";
  errorGeneral.textContent = "";

  if (!nombre) {
    errorNombre.textContent = "El nombre es obligatorio";
    return;
  }

  const isEdit = !!editingId;

  const res = await fetch(
    isEdit ? `${API}/${editingId}` : API,
    {
      method: isEdit ? "PUT" : "POST",
      headers: authHeaders(),
      body: JSON.stringify({ nombre, descripcion })
    }
  );

  if (!res.ok) {
    const text = await res.text();

    if (text.includes("EMPTY_NAME")) {
      errorNombre.textContent = "El nombre es obligatorio";
    } else if (text.includes("DUPLICATE_NAME")) {
      errorNombre.textContent = "Ya existe un producto con ese nombre";
    } else {
      errorGeneral.textContent = "Error al guardar el producto";
    }

    return;
  }

  closeModal();
  loadProductos();

  showToast(
    isEdit ? "Producto actualizado" : "Producto creado",
    "success"
  );
}

/* =========================
   DELETE MODAL
========================= */
function openDeleteModal(id) {
  const producto = productosOriginal.find(p => p.id === id);
  if (!producto) return;

  deleteTargetId = id;

  document.getElementById("confirmText").innerText =
    `¿Seguro que quieres eliminar "${producto.nombre}"?`;

  document.getElementById("confirmModal").style.display = "flex";
}

function closeConfirm() {
  document.getElementById("confirmModal").style.display = "none";
  deleteTargetId = null;
}

/* =========================
   DELETE BUTTON
========================= */
document.addEventListener("DOMContentLoaded", () => {

  const btn = document.getElementById("confirmDeleteBtn");
  if (!btn) return;

  btn.onclick = async () => {

    if (!deleteTargetId) return;

    const res = await fetch(`${API}/${deleteTargetId}`, {
      method: "DELETE",
      headers: authHeaders()
    });

    if (!res.ok) {
      showToast("Error al eliminar producto", "error");
      return;
    }

    closeConfirm();
    loadProductos();

    showToast("Producto eliminado", "success");
  };
});

/* =========================
   INIT
========================= */
loadProductos();