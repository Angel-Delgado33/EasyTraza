const API = "/api/proveedores";

let proveedoresOriginal = [];
let editingId = null;

/* =========================
   TOKEN + HEADERS
========================= */
function getToken() {
  return localStorage.getItem("token");
}

function authHeaders() {
  const token = getToken();

  return {
    "Content-Type": "application/json",
    ...(token ? { "Authorization": "Bearer " + token } : {})
  };
}

/* =========================
   LOAD
========================= */
async function loadProveedores() {

  const res = await fetch(API, {
    headers: authHeaders()
  });

  if (!res.ok) {
    console.error("Error cargando proveedores:", res.status);
    return;
  }

  proveedoresOriginal = await res.json();
  renderTable(proveedoresOriginal);
}

/* =========================
   RENDER
========================= */
function renderTable(data) {
  const tbody = document.getElementById("tablaProveedores");
  tbody.innerHTML = "";

  data.forEach(p => {
    tbody.innerHTML += `
      <tr>
        <td>${p.nombre}</td>
        <td>${p.telefono}</td>
        <td>${p.correo}</td>
        <td>${p.direccion}</td>
        <td>
          <button onclick="editProveedor(${p.id})">✏️</button>
          <button onclick="deleteProveedor(${p.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* =========================
   SEARCH
========================= */
function filterProveedores() {
  const value = document.getElementById("searchInput").value.toLowerCase();

  const filtrados = proveedoresOriginal.filter(p =>
    p.nombre.toLowerCase().includes(value)
  );

  renderTable(filtrados);
}

/* =========================
   VALIDACIONES
========================= */
function validarTelefono(tel) {
  return /^[0-9]{9}$/.test(tel);
}

function validarCorreo(correo) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(correo);
}

/* =========================
   EDIT
========================= */
function editProveedor(id) {
  const p = proveedoresOriginal.find(x => x.id === id);
  if (!p) return;

  document.getElementById("nombre").value = p.nombre;
  document.getElementById("telefono").value = p.telefono;
  document.getElementById("correo").value = p.correo;
  document.getElementById("direccion").value = p.direccion;
  document.getElementById("observaciones").value = p.observaciones;

  document.getElementById("modalTitle").textContent = "Editar proveedor";
  document.getElementById("btnSave").textContent = "Actualizar";

  editingId = id;

  openModal();
}

/* =========================
   MODAL
========================= */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";

  document.getElementById("nombre").value = "";
  document.getElementById("telefono").value = "";
  document.getElementById("correo").value = "";
  document.getElementById("direccion").value = "";
  document.getElementById("observaciones").value = "";

  document.getElementById("errorNombre").textContent = "";
  document.getElementById("errorTelefono").textContent = "";
  document.getElementById("errorCorreo").textContent = "";

  document.getElementById("modalTitle").textContent = "Nuevo proveedor";
  document.getElementById("btnSave").textContent = "Guardar";

  editingId = null;
}

/* =========================
   SAVE
========================= */
async function saveProveedor() {

  const nombre = document.getElementById("nombre").value.trim();
  const telefono = document.getElementById("telefono").value;
  const correo = document.getElementById("correo").value;
  const direccion = document.getElementById("direccion").value;
  const observaciones = document.getElementById("observaciones").value;

  let valid = true;

  document.getElementById("errorNombre").textContent = "";
  document.getElementById("errorTelefono").textContent = "";
  document.getElementById("errorCorreo").textContent = "";

  if (!nombre) {
    document.getElementById("errorNombre").textContent = "El nombre es obligatorio";
    valid = false;
  }

  if (!validarTelefono(telefono)) {
    document.getElementById("errorTelefono").textContent = "Teléfono debe tener 9 dígitos";
    valid = false;
  }

  if (!validarCorreo(correo)) {
    document.getElementById("errorCorreo").textContent = "Correo no válido";
    valid = false;
  }

  if (!valid) return;

  const proveedor = {
    nombre,
    telefono,
    correo,
    direccion,
    observaciones
  };

  const headers = authHeaders();

  let res;

  if (editingId) {
    res = await fetch(`${API}/${editingId}`, {
      method: "PUT",
      headers,
      body: JSON.stringify(proveedor)
    });
  } else {
    res = await fetch(API, {
      method: "POST",
      headers,
      body: JSON.stringify(proveedor)
    });
  }

  if (!res.ok) {
    console.error("Error guardando proveedor:", res.status);
    return;
  }

  closeModal();
  loadProveedores();
}

/* =========================
   DELETE
========================= */
async function deleteProveedor(id) {

  const res = await fetch(`${API}/${id}`, {
    method: "DELETE",
    headers: authHeaders()
  });

  if (!res.ok) {
    console.error("Error eliminando proveedor:", res.status);
    return;
  }

  loadProveedores();
}

/* =========================
   INIT
========================= */
loadProveedores();