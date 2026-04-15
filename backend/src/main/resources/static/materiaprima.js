const API = "http://localhost:8080/materias-primas";

let materiasOriginal = [];
let editingId = null;
/* ===== LOAD ===== */
async function loadMaterias() {
  const res = await fetch(API);
  materiasOriginal = await res.json();
  renderTable(materiasOriginal);
}

/* ===== RENDER ===== */
function renderTable(data) {
  const tbody = document.getElementById("tablaMaterias");
  tbody.innerHTML = "";

  data.forEach(m => {
    tbody.innerHTML += `
      <tr>
        <td>${m.nombre}</td>
        <td>${m.descripcion}</td>
        <td>
          <button onclick="editMateria(${m.id})">✏️</button>
          <button onclick="deleteMateria(${m.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* ===== SEARCH ===== */
function filterMaterias() {
  const value = document.getElementById("searchInput").value.toLowerCase();

  const filtradas = materiasOriginal.filter(m =>
    m.nombre.toLowerCase().includes(value)
  );

  renderTable(filtradas);
}

/* ===== EDIT ===== */
function editMateria(id) {
  const m = materiasOriginal.find(m => m.id === id);

  document.getElementById("nombre").value = m.nombre;
  document.getElementById("descripcion").value = m.descripcion;

  document.getElementById("modalTitle").textContent = "Editar Materia Prima";
  document.getElementById("btnSave").textContent = "Actualizar";

  editingId = id;

  openModal();
}

/* ===== MODAL ===== */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";

  document.getElementById("nombre").value = "";
  document.getElementById("descripcion").value = "";

  document.getElementById("modalTitle").textContent = "Nueva Materia Prima";
  document.getElementById("btnSave").textContent = "Guardar";

  editingId = null;
}

/* ===== SAVE ===== */
async function saveMateria() {
  const nombre = document.getElementById("nombre").value;
  const descripcion = document.getElementById("descripcion").value;

  const materia = { nombre, descripcion };

  if (editingId) {
    await fetch(`${API}/${editingId}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(materia)
    });
  } else {
    await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(materia)
    });
  }

  closeModal();
  loadMaterias();
}

/* ===== DELETE ===== */
async function deleteMateria(id) {
  await fetch(`${API}/${id}`, { method: "DELETE" });
  loadMaterias();
}

/* ===== INIT ===== */
loadMaterias();