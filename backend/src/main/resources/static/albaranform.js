const API = "/api/albaranes";
const API_PROV = "/api/proveedores";
const API_MP = "/api/materias-primas";

let lots = [];
let materias = [];

const urlParams = new URLSearchParams(window.location.search);
const albaraId = urlParams.get("id");

function getToken() {
    return localStorage.getItem("token");
}

function headers() {
    return {
        "Authorization": "Bearer " + getToken(),
        "Content-Type": "application/json"
    };
}

window.onload = async () => {

    await cargarMaterias();
    await cargarProveedores();

    if (albaraId) {
        cargarAlbara(albaraId);
    }
};

async function cargarProveedores() {
    const res = await fetch(API_PROV, {headers: headers()});
    const data = await res.json();

    const select = document.getElementById("proveidor");
    select.innerHTML = `<option value="">Seleccionar</option>`;

    data.forEach(p => {
        select.innerHTML += `
      <option value="${p.id}">
        ${p.nom || p.nombre}
      </option>
    `;
    });
}

async function cargarMaterias() {
    const res = await fetch(API_MP, {headers: headers()});
    materias = await res.json();
}

function cargarAlbara(id) {

    fetch(`${API}/${id}`, {headers: headers()})
            .then(r => r.json())
            .then(data => {

                document.getElementById("numeroAlbara").value = data.numeroAlbara;
                document.getElementById("dataEntrada").value = data.dataEntrada;

                lots = data.lots || [];

                document.getElementById("proveidor").value = data.proveidorId;

                renderLotes();
            });
}

function addLote() {
    lots.push({
        loteCodigo: "",
        materiaPrimaId: "",
        estat: "DISPONIBLE",
        dataConsumPreferent: "",
        quantitat: ""
    });

    renderLotes();
}

function renderLotes() {

    const container = document.getElementById("lotesContainer");
    container.innerHTML = "";

    lots.forEach((l, i) => {

        container.innerHTML += `
      <div class="lote-row">

        <input placeholder="Código lote"
          value="${l.loteCodigo || ""}"
          onchange="lots[${i}].loteCodigo=this.value">

        <select onchange="lots[${i}].materiaPrimaId=this.value">
          <option value="">Materia</option>
          ${materias.map(m => `
            <option value="${m.id}" ${m.id == l.materiaPrimaId ? "selected" : ""}>
              ${m.nombre}
            </option>
          `).join("")}
        </select>

        <input type="date"
          value="${l.dataConsumPreferent || ""}"
          onchange="lots[${i}].dataConsumPreferent=this.value">

        <input placeholder="Cantidad"
          value="${l.quantitat || ""}"
          onchange="lots[${i}].quantitat=this.value">
        <div class="form-group">
        
  <label>Estado</label>
  <select onchange="lots[${i}].estat=this.value">
    <option value="DISPONIBLE" ${l.estat === "DISPONIBLE" ? "selected" : ""}>Disponible</option>
    <option value="ABIERTO" ${l.estat === "ABIERTO" ? "selected" : ""}>Abierto</option>
    <option value="ACABADO" ${l.estat === "ACABADO" ? "selected" : ""}>Acabado</option>
  </select>
</div>

        <button onclick="removeLote(${i})">X</button>

      </div>
    `;
    });
}

function removeLote(i) {
    lots.splice(i, 1);
    renderLotes();
}

function guardarAlbara() {

    const dto = {
        numeroAlbara: document.getElementById("numeroAlbara").value,
        dataEntrada: document.getElementById("dataEntrada").value,
        proveidorId: document.getElementById("proveidor").value,
        lots: lots.map(l => ({
                loteId: l.loteId || null,
                loteCodigo: l.loteCodigo,
                materiaPrimaId: l.materiaPrimaId,
                estat: l.estat || "DISPONIBLE",
                dataConsumPreferent: l.dataConsumPreferent,
                quantitat: l.quantitat
            }))
    };

    const isEdit = !!albaraId;

    fetch(isEdit ? `${API}/${albaraId}` : API, {
        method: isEdit ? "PUT" : "POST",
        headers: headers(),
        body: JSON.stringify(dto)
    })
            .then(r => {
                if (!r.ok)
                    return r.text().then(t => {
                        throw new Error(t);
                    });

                alert(isEdit ? "Albarán actualizado" : "Albarán creado");
                window.location.href = "/albaranes.html";
            })
            .catch(err => {
                console.error(err);
                alert("Error guardando albarán (revisa consola)");
            });
}