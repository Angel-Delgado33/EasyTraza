const API = "/api/materias-primas";

let materiasOriginal = [];
let editingId = null;

/* =========================
   TOKEN HELPER
========================= */
function getToken() {
  return localStorage.getItem("token");
}

/* =========================
   HEADERS HELPER
========================= */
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
async function loadMaterias() {

  try {
    const res = await fetch(API, {
      headers: authHeaders()
    });

    if (!res.ok) {
      console.error("Error cargando materias:", res.status);
      return;
    }

    materiasOriginal = await res.json();
    renderTable(materiasOriginal);

  } catch (err) {
    console.error("Error de red:", err);
  }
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
        <td>${m.descripcion}</td>
        <td>
          <button onclick="editMateria(${m.id})">✏️</button>
          <button onclick="deleteMateria(${m.id})">🗑️</button>
        </td>
      </tr>
    `;
  });
}

/* =========================
   SEARCH
========================= */
function filterMaterias() {
  const value = document.getElementById("searchInput").value.toLowerCase();

  const filtradas = materiasOriginal.filter(m =>
    m.nombre.toLowerCase().includes(value)
  );

  renderTable(filtradas);
}

/* =========================
   EDIT
========================= */
function editMateria(id) {
  const m = materiasOriginal.find(x => x.id === id);
  if (!m) return;

  document.getElementById("nombre").value = m.nombre;
  document.getElementById("descripcion").value = m.descripcion;

  document.getElementById("modalTitle").textContent = "Editar Materia Prima";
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
  document.getElementById("descripcion").value = "";

  document.getElementById("modalTitle").textContent = "Nueva Materia Prima";
  document.getElementById("btnSave").textContent = "Guardar";

  editingId = null;
}

/* =========================
   SAVE (POST / PUT)
========================= */
async function saveMateria() {

  const materia = {
    nombre: document.getElementById("nombre").value,
    descripcion: document.getElementById("descripcion").value
  };

  const headers = authHeaders();

  let res;

  try {
    if (editingId) {
      res = await fetch(`${API}/${editingId}`, {
        method: "PUT",
        headers,
        body: JSON.stringify(materia)
      });
    } else {
      res = await fetch(API, {
        method: "POST",
        headers,
        body: JSON.stringify(materia)
      });
    }

    if (!res.ok) {
      console.error("Error guardando materia:", res.status);
      return;
    }

    closeModal();
    loadMaterias();

  } catch (err) {
    console.error("Error de red:", err);
  }
}

/* =========================
   DELETE
========================= */
async function deleteMateria(id) {

  try {
    const res = await fetch(`${API}/${id}`, {
      method: "DELETE",
      headers: authHeaders()
    });

    if (!res.ok) {
      console.error("Error eliminando materia:", res.status);
      return;
    }

    loadMaterias();

  } catch (err) {
    console.error("Error de red:", err);
  }
}

/* =========================
   INIT
========================= */
loadMaterias();