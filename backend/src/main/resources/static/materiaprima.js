const API = "/api/materias-primas";

let materiasOriginal = [];
let editingId = null;
let deleteTargetId = null;

const user = JSON.parse(localStorage.getItem("usuario") || "null");

if (!user || (user.rol || "").toUpperCase() !== "ADMIN") {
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
async function loadMaterias() {
  const res = await fetch(API, { headers: authHeaders() });

  if (!res.ok) {
    showToast("Error cargando materias primas", "error");
    return;
  }

  materiasOriginal = await res.json();
  renderTable(materiasOriginal);
}

/* =========================
   RENDER
========================= */
function renderTable(data) {
  const tbody = document.getElementById("tablaMaterias");
  tbody.innerHTML = "";

  data.forEach(m => {
    tbody.innerHTML += `
      <tr>
        <td>${m.nombre}</td>
        <td>${m.descripcion || ""}</td>
        <td>
          <button onclick="editMateria(${m.id})">✏️</button>
          <button onclick="openDeleteModal(${m.id})">🗑️</button>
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
function editMateria(id) {
  const m = materiasOriginal.find(x => x.id === id);
  if (!m) return;

  document.getElementById("nombre").value = m.nombre;
  document.getElementById("descripcion").value = m.descripcion || "";

  editingId = id;
  openModal();
}

/* =========================
   SAVE (CON TOAST)
========================= */
async function saveMateria() {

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
      errorNombre.textContent = "Ya existe una materia prima con ese nombre";
    } else {
      errorGeneral.textContent = "Error al guardar la materia prima";
    }

    return;
  }

  closeModal();
  loadMaterias();

  // 🔥 TOAST
  showToast(
    isEdit ? "Materia prima actualizada" : "Materia prima creada",
    "success"
  );
}

/* =========================
   DELETE MODAL
========================= */
function openDeleteModal(id) {
  const materia = materiasOriginal.find(m => m.id === id);
  if (!materia) return;

  deleteTargetId = id;

  document.getElementById("confirmText").innerText =
    `¿Seguro que quieres eliminar "${materia.nombre}"?`;

  document.getElementById("confirmModal").style.display = "flex";
}

function closeConfirm() {
  document.getElementById("confirmModal").style.display = "none";
  deleteTargetId = null;
}

/* =========================
   DELETE BUTTON (CON TOAST)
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
      showToast("Error al eliminar materia prima", "error");
      return;
    }

    closeConfirm();
    loadMaterias();

    // 🔥 TOAST
    showToast("Materia prima eliminada", "success");
  };
});

/* =========================
   INIT
========================= */
loadMaterias();