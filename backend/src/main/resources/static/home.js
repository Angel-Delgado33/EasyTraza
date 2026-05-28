const API = "/api/usuaris";

let users = [];
let editingId = null;
let deleteTargetId = null;

/* =========================
   TOKEN
========================= */
function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Content-Type": "application/json",
    "Authorization": "Bearer " + getToken()
  };
}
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
   LOAD
========================= */
async function loadUsers() {
  const res = await fetch(API, { headers: headers() });

  if (!res.ok) {
    showToast("Error cargando usuarios", "error");
    return;
  }

  users = await res.json();
  render();
}

/* =========================
   RENDER
========================= */
function render() {
  const tbody = document.getElementById("tablaUsers");
  tbody.innerHTML = "";

  users.forEach(u => {
    tbody.innerHTML += `
      <tr>
        <td>${u.nombreCompleto}</td>
        <td>${u.email}</td>
        <td>${u.rol}</td>
        <td>
          <button class="edit" onclick="editUser(${u.id})">✏️</button>
          <button class="delete" onclick="openDeleteModal(${u.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* =========================
   FILTER
========================= */
function filterUsers() {
  const v = document.getElementById("search").value.toLowerCase();

  const filtered = users.filter(u =>
    u.nombreCompleto.toLowerCase().includes(v) ||
    u.email.toLowerCase().includes(v)
  );

  const tbody = document.getElementById("tablaUsers");
  tbody.innerHTML = "";

  filtered.forEach(u => {
    tbody.innerHTML += `
      <tr>
        <td>${u.nombreCompleto}</td>
        <td>${u.email}</td>
        <td>${u.rol}</td>
        <td>
          <button class="edit" onclick="editUser(${u.id})">✏️</button>
          <button class="delete" onclick="openDeleteModal(${u.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* =========================
   MODAL USER
========================= */
function openModal() {

  document.getElementById("modal").style.display = "flex";
}

function closeModal() {

  document.getElementById("modal").style.display = "none";

  document.getElementById("nombre").value = "";
  document.getElementById("email").value = "";
  document.getElementById("password").value = "";
  document.getElementById("rol").value = "TREBALLADOR";

  document.getElementById("modalTitle").textContent = "Nuevo usuario";
  document.getElementById("btnSave").textContent = "Guardar";

  // RESET BLOQUEOS
  document.getElementById("password").disabled = false;
  document.getElementById("rol").disabled = false;

  editingId = null;
}

/* =========================
   EDIT
========================= */
function editUser(id) {

  const u = users.find(x => x.id === id);

  if (!u) return;

  openModal();

  document.getElementById("nombre").value = u.nombreCompleto;
  document.getElementById("email").value = u.email;
  document.getElementById("rol").value = u.rol;

  document.getElementById("password").value = "";

  // BLOQUEAR PASSWORD EN EDICIÓN
  document.getElementById("password").disabled = true;

  // BLOQUEAR ROL SI ES EL ADMIN PRINCIPAL
  document.getElementById("rol").disabled = (id === 1);

  document.getElementById("modalTitle").textContent = "Editar usuario";
  document.getElementById("btnSave").textContent = "Actualizar";

  editingId = id;
}

/* =========================
   SAVE
========================= */
async function saveUser() {

  const passwordValue = document.getElementById("password").value;

  const user = {
    nombreCompleto: document.getElementById("nombre").value,
    email: document.getElementById("email").value,
    rol: document.getElementById("rol").value
  };

  if (!editingId && !passwordValue.trim()) {
    showToast("La contraseña es obligatoria", "error");
    return;
  }

  // SOLO permitir password al crear
if (!editingId && passwordValue.trim()) {
  user.password = passwordValue;
}

  const url = editingId ? `${API}/${editingId}` : API;
  const method = editingId ? "PUT" : "POST";

  const res = await fetch(url, {
    method,
    headers: headers(),
    body: JSON.stringify(user)
  });

  if (!res.ok) {
    const text = await res.text();
    showToast("Error: " + text, "error");
    return;
  }

  closeModal();
  loadUsers();

  showToast(
    editingId ? "Usuario actualizado" : "Usuario creado",
    "success"
  );
}

/* =========================
   DELETE MODAL
========================= */
function openDeleteModal(id) {
  const user = users.find(u => u.id === id);
  if (!user) return;

  deleteTargetId = id;

  document.getElementById("confirmText").innerText =
    `¿Seguro que quieres eliminar a ${user.nombreCompleto}?`;

  document.getElementById("confirmModal").style.display = "flex";
}

function closeConfirm() {
  document.getElementById("confirmModal").style.display = "none";
  deleteTargetId = null;
}

/* botón confirmar eliminación */
document.addEventListener("DOMContentLoaded", () => {
  const btn = document.getElementById("confirmDeleteBtn");

  btn.addEventListener("click", async () => {

    if (!deleteTargetId) return;

    const res = await fetch(`${API}/${deleteTargetId}`, {
      method: "DELETE",
      headers: headers()
    });

    if (!res.ok) {
      showToast("Error al eliminar usuario", "error");
      return;
    }

    showToast("Usuario eliminado", "success");

    closeConfirm();
    loadUsers();
  });
});

/* =========================
   INIT
========================= */
loadUsers();