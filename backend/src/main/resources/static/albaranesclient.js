const API = "/api/albara-client";

function headers() {
    return {
        "Authorization": "Bearer " + localStorage.getItem("token"),
        "Content-Type": "application/json"
    };
}

window.onload = cargar;

function cargar() {

    fetch(API, {headers: headers()})
            .then(r => {
                if (!r.ok)
                    throw new Error("Error cargando albaranes");
                return r.json();
            })
            .then(data => {

                const tbody = document.getElementById("tablaAlbaranesClient");
                tbody.innerHTML = "";

                data.forEach(a => {

                    tbody.innerHTML += `
          <tr>
            <td>${a.id ?? "-"}</td>
            <td>${a.client?.nombre ?? "-"}</td>
            <td>${formatearFecha(a.dataHora)}</td>
            <td>${a.estat ?? "-"}</td>
            <td>
  <button onclick="ver(${a.id})">👁</button>

  ${a.estat !== "LLIURAT" ? `
    <button onclick="editar(${a.id})">✏️</button>
    <button onclick="eliminar(${a.id})">🗑</button>
  ` : `
    <span class="badge"></span>
  `}
</td>
          </tr>
        `;
                });
            })
            .catch(err => {
                console.error(err);
                alert("Error cargando albaranes de cliente");
            });
}

function ver(id) {
    window.location.href = "/albaranesclientform.html?id=" + id + "&view=true";
}

function editar(id) {
    window.location.href = "/albaranesclientform.html?id=" + id;
}

function eliminar(id) {

    if (!confirm("¿Eliminar este albarán?"))
        return;

    fetch(`${API}/${id}`, {
        method: "DELETE",
        headers: headers()
    })
            .then(r => {
                if (!r.ok)
                    throw new Error();
                cargar();
            })
            .catch(() => alert("Error eliminando"));
}

function formatearFecha(f) {
    if (!f)
        return "-";
    return new Date(f).toLocaleDateString("es-ES");
}