const API = "http://localhost:8080/materias-primas";

let materias = [];

/* ===== CARGAR DATOS ===== */
async function loadMaterias() {
  const res = await fetch(API);
  materias = await res.json();

  const tbody = document.getElementById("tablaMaterias");
  tbody.innerHTML = "";

  materias.forEach(m => {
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

/* ===== MODAL ===== */
function openModal() {
  document.getElementById("modal").style.display = "flex";
}

function closeModal() {
  document.getElementById("modal").style.display = "none";
  document.getElementById("nombre").value = "";
  document.getElementById("descripcion").value = "";
}

/* ===== CREAR ===== */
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

/* ===== BORRAR ===== */
async function deleteMateria(id) {
  await fetch(`${API}/${id}`, {
    method: "DELETE"
  });

  loadMaterias();
}

/* ===== INIT ===== */
loadMaterias();