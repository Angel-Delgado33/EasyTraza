const API = "http://localhost:8080/materias-primas";

let materiasOriginal = [];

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

/* ===== MODAL ===== */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";
  document.getElementById("nombre").value = "";
  document.getElementById("descripcion").value = "";
}

/* ===== CREATE ===== */
async function saveMateria() {
  const nombre = document.getElementById("nombre").value;
  const descripcion = document.getElementById("descripcion").value;

  await fetch(API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ nombre, descripcion })
  });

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