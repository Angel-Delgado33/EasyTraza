const API = "/api/clientes";

let clientesOriginal = [];
let editingId = null;
let deleteTargetId = null;
let isViewMode = false;

const user = JSON.parse(localStorage.getItem("usuario"));

if (!user || user.rol !== "ADMIN") {
  window.location.href = "/sinpermiso.html";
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

/* ================= AUTH ================= */
function getToken() {
  return localStorage.getItem("token");
}

function authHeaders() {
  return {
    "Content-Type": "application/json",
    ...(getToken() ? { "Authorization": "Bearer " + getToken() } : {})
  };
}

/* ================= LOAD ================= */
async function loadClientes() {
  const res = await fetch(API, { headers: authHeaders() });

  if (!res.ok) {
    showToast("Error cargando clientes", "error");
    return;
  }

  clientesOriginal = await res.json();
  renderTable(clientesOriginal);
}

/* ================= RENDER ================= */
function renderTable(data) {
  const tbody = document.getElementById("tablaClientes");
  tbody.innerHTML = "";

  data.forEach(c => {
    tbody.innerHTML += `
      <tr>
        <td>${c.nombre}</td>
        <td>${c.documentoFiscal}</td>
        <td>${c.telefono}</td>
        <td>${c.correo}</td>
        <td>${c.direccion}</td>
        <td>
          <button onclick="viewCliente(${c.id})">👁️</button>
          <button onclick="editCliente(${c.id})">✏️</button>
          <button onclick="openDeleteModal(${c.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* ================= SEARCH ================= */
function filterClientes() {
  const value = document.getElementById("searchInput").value.toLowerCase();

  const filtrados = clientesOriginal.filter(c =>
    c.nombre.toLowerCase().includes(value) ||
    (c.documentoFiscal || "").toLowerCase().includes(value)
  );

  renderTable(filtrados);
}

/* ================= MODAL ================= */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";

  ["nombre","documentoFiscal","telefono","correo","direccion","observaciones"]
    .forEach(id => {
      document.getElementById(id).value = "";
      document.getElementById(id).disabled = false;
    });

  document.getElementById("btnSave").style.display = "block";

  editingId = null;
  isViewMode = false;
}

/* ================= VIEW ================= */
function viewCliente(id) {
  const c = clientesOriginal.find(x => x.id === id);
  if (!c) return;

  nombre.value = c.nombre;
  documentoFiscal.value = c.documentoFiscal;
  telefono.value = c.telefono;
  correo.value = c.correo;
  direccion.value = c.direccion;
  observaciones.value = c.observaciones;

  document.getElementById("modalTitle").innerText = "Ver cliente";
  document.getElementById("btnSave").style.display = "none";

  ["nombre","documentoFiscal","telefono","correo","direccion","observaciones"]
    .forEach(id => document.getElementById(id).disabled = true);

  openModal();
}

/* ================= EDIT ================= */
function editCliente(id) {
  const c = clientesOriginal.find(x => x.id === id);
  if (!c) return;

  nombre.value = c.nombre;
  documentoFiscal.value = c.documentoFiscal;
  telefono.value = c.telefono;
  correo.value = c.correo;
  direccion.value = c.direccion;
  observaciones.value = c.observaciones;

  editingId = id;

  document.getElementById("modalTitle").innerText = "Editar cliente";
  document.getElementById("btnSave").innerText = "Actualizar";

  openModal();
}

/* ================= VALIDACIONES ================= */
function validarTelefono(t) {
  return /^[0-9]{9}$/.test(t);
}

function validarDocumento(d) {
  return /^[0-9A-Z]{8,12}$/.test(d);
}

function validarCorreo(c) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(c);
}

/* ================= SAVE ================= */
async function saveCliente() {

  const nombre = document.getElementById("nombre").value.trim();
  const documentoFiscal = document.getElementById("documentoFiscal").value.trim();
  const telefono = document.getElementById("telefono").value.trim();
  const correo = document.getElementById("correo").value.trim();
  const direccion = document.getElementById("direccion").value.trim();
  const observaciones = document.getElementById("observaciones").value.trim();

  if (!nombre || !validarDocumento(documentoFiscal) ||
      !validarTelefono(telefono) || !validarCorreo(correo)) {
    showToast("Datos inválidos", "error");
    return;
  }

  const cliente = {
    nombre,
    documentoFiscal,
    telefono,
    correo,
    direccion,
    observaciones
  };

  const res = await fetch(
    editingId ? `${API}/${editingId}` : API,
    {
      method: editingId ? "PUT" : "POST",
      headers: authHeaders(),
      body: JSON.stringify(cliente)
    }
  );

  if (!res.ok) {
    showToast("Error guardando", "error");
    return;
  }

  showToast("Guardado correctamente");
  closeModal();
  loadClientes();
}

/* ================= DELETE ================= */
function openDeleteModal(id) {
  const c = clientesOriginal.find(x => x.id === id);

  deleteTargetId = id;
  document.getElementById("confirmText").innerText =
    `¿Eliminar cliente "${c.nombre}"?`;

  document.getElementById("confirmModal").style.display = "flex";
}

function closeConfirm() {
  document.getElementById("confirmModal").style.display = "none";
}

/* ================= INIT ================= */
document.addEventListener("DOMContentLoaded", () => {

  document.getElementById("confirmDeleteBtn").onclick = async () => {

    const res = await fetch(`${API}/${deleteTargetId}`, {
      method: "DELETE",
      headers: authHeaders()
    });

    if (!res.ok) {
      showToast("Error eliminando", "error");
      return;
    }

    showToast("Eliminado");
    closeConfirm();
    loadClientes();
  };

  loadClientes();
});
