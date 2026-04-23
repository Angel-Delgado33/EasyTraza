const API = "/api/albaranes";

function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Authorization": "Bearer " + getToken(),
    "Content-Type": "application/json"
  };
}

window.onload = cargarAlbaranes;

function cargarAlbaranes() {

  fetch(API, { headers: headers() })
    .then(r => {
      if (!r.ok) throw new Error();
      return r.json();
    })
    .then(data => {

      const tbody = document.getElementById("tablaAlbaranes");
      tbody.innerHTML = "";

      data.forEach(a => {

        tbody.innerHTML += `
          <tr>
            <td>${a.id}</td>
            <td>${a.numeroAlbara ?? "-"}</td>
            <td>${formatearFecha(a.dataEntrada)}</td>
            <td>
              <button onclick="ver(${a.id})">👁</button>
              <button onclick="editar(${a.id})">✏️</button>
              <button onclick="eliminar(${a.id})">🗑️</button>
            </td>
          </tr>
        `;
      });
    })
    .catch(() => alert("Error cargando albaranes"));
}

function ver(id) {
  window.location.href = "/albarandetail.html?id=" + id;
}

function editar(id) {
  window.location.href = "/albaranform.html?id=" + id;
}

function eliminar(id) {

  if (!confirm("¿Seguro que quieres eliminar este albarán?")) return;

  fetch(`${API}/${id}`, {
    method: "DELETE",
    headers: headers()
  })
    .then(r => {
      if (!r.ok) throw new Error();
      cargarAlbaranes();
    })
    .catch(() => alert("Error eliminando"));
}

function formatearFecha(f) {
  if (!f) return "-";
  return new Date(f).toLocaleDateString("es-ES");
}