const API = "/api/proveedores";

let proveedoresOriginal = [];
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

/* ================= HEADERS ================= */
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
async function loadProveedores() {
  const res = await fetch(API, { headers: authHeaders() });

  if (!res.ok) {
    showToast("Error cargando proveedores", "error");
    return;
  }

  proveedoresOriginal = await res.json();
  renderTable(proveedoresOriginal);
}

/* ================= RENDER ================= */
function renderTable(data) {
  const tbody = document.getElementById("tablaProveedores");
  tbody.innerHTML = "";

  data.forEach(p => {
    tbody.innerHTML += `
      <tr>
        <td>${p.nombre}</td>
        <td>${p.documentoFiscal}</td>
        <td>${p.telefono}</td>
        <td>${p.correo}</td>
        <td>${p.direccion}</td>
        <td>
          <button onclick="viewProveedor(${p.id})" title="Ver">👁️</button>
          <button onclick="editProveedor(${p.id})" title="Editar">✏️</button>
          <button onclick="openDeleteModal(${p.id})" title="Eliminar">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* ================= SEARCH ================= */
function filterProveedores() {
  const value = document.getElementById("searchInput").value.toLowerCase();

  const filtrados = proveedoresOriginal.filter(p =>
    p.nombre.toLowerCase().includes(value) ||
    (p.documentoFiscal || "").toLowerCase().includes(value)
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

/* ================= BLOQUEAR INPUTS ================= */
function bloquearInputs(bloquear) {
  ["nombre","documentoFiscal","telefono","correo","direccion","observaciones"]
    .forEach(id => {
      document.getElementById(id).disabled = bloquear;
    });
}

/* ================= VIEW ================= */
function viewProveedor(id) {
  const p = proveedoresOriginal.find(x => x.id === id);
  if (!p) return;

  nombre.value = p.nombre;
  documentoFiscal.value = p.documentoFiscal;
  telefono.value = p.telefono;
  correo.value = p.correo;
  direccion.value = p.direccion;
  observaciones.value = p.observaciones;

  isViewMode = true;

  document.getElementById("modalTitle").innerText = "Ver proveedor";
  document.getElementById("btnSave").style.display = "none";

  bloquearInputs(true);

  openModal();
}

/* ================= EDIT ================= */
function editProveedor(id) {
  const p = proveedoresOriginal.find(x => x.id === id);
  if (!p) return;

  nombre.value = p.nombre;
  documentoFiscal.value = p.documentoFiscal;
  telefono.value = p.telefono;
  correo.value = p.correo;
  direccion.value = p.direccion;
  observaciones.value = p.observaciones;

  editingId = id;
  isViewMode = false;

  document.getElementById("modalTitle").innerText = "Editar proveedor";
  document.getElementById("btnSave").innerText = "Actualizar";
  document.getElementById("btnSave").style.display = "block";

  bloquearInputs(false);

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
async function saveProveedor() {

  const nombre = document.getElementById("nombre").value.trim();
  const documentoFiscal = document.getElementById("documentoFiscal").value.trim();
  const telefono = document.getElementById("telefono").value.trim();
  const correo = document.getElementById("correo").value.trim();
  const direccion = document.getElementById("direccion").value.trim();
  const observaciones = document.getElementById("observaciones").value.trim();

  let valid = true;

  if (!nombre) {
    showToast("Nombre obligatorio", "error");
    valid = false;
  }

  if (!validarDocumento(documentoFiscal)) {
    showToast("CIF/DNI inválido", "error");
    valid = false;
  }

  if (!validarTelefono(telefono)) {
    showToast("Teléfono inválido", "error");
    valid = false;
  }

  if (!validarCorreo(correo)) {
    showToast("Correo inválido", "error");
    valid = false;
  }

  if (!valid) return;

  const proveedor = {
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
      body: JSON.stringify(proveedor)
    }
  );

  if (!res.ok) {
    showToast("Error guardando", "error");
    return;
  }

  showToast(editingId ? "Actualizado" : "Creado", "success");
  closeModal();
  loadProveedores();
}

/* ================= DELETE ================= */
function openDeleteModal(id) {
  const p = proveedoresOriginal.find(x => x.id === id);

  deleteTargetId = id;

  document.getElementById("confirmText").innerText =
    `¿Eliminar proveedor "${p.nombre}"?`;

  document.getElementById("confirmModal").style.display = "flex";
}

function closeConfirm() {
  document.getElementById("confirmModal").style.display = "none";
  deleteTargetId = null;
}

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

    showToast("Eliminado correctamente", "success");
    closeConfirm();
    loadProveedores();
  };
});

/* ================= INIT ================= */
loadProveedores();