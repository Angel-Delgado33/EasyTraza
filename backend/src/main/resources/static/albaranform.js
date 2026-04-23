const API = "/api/albaranes";
const API_PROV = "/api/proveedores";
const API_MP = "/api/materias-primas";

let lots = [];
let materias = [];

const urlParams = new URLSearchParams(window.location.search);
const albaraId = urlParams.get("id");
const isView = urlParams.get("view") === "true";

/* ================= TOKEN ================= */
function getToken() {
    return localStorage.getItem("token");
}

function headers() {
    return {
        "Authorization": "Bearer " + getToken(),
        "Content-Type": "application/json"
    };
}

/* ================= TOASTS ================= */
function showToast(message, type = "success") {

    const container = document.getElementById("toast-container");

    const toast = document.createElement("div");
    toast.className = `toast ${type}`;
    toast.innerText = message;

    container.appendChild(toast);

    setTimeout(() => toast.remove(), 3000);
}

/* ================= ERRORES ================= */
function setError(inputId, message) {

    const input = document.getElementById(inputId);
    if (!input) return;

    input.classList.add("input-error");

    let error = input.nextElementSibling;

    if (!error || !error.classList.contains("error")) {
        error = document.createElement("span");
        error.className = "error";
        input.parentNode.appendChild(error);
    }

    error.innerText = message;
}

function clearErrors() {
    document.querySelectorAll(".error").forEach(e => e.remove());
    document.querySelectorAll(".input-error").forEach(i => i.classList.remove("input-error"));
}

/* ================= INIT ================= */
window.onload = async () => {

    await cargarMaterias();
    await cargarProveedores();

    setTitulo();

    if (albaraId) cargarAlbara(albaraId);
    else aplicarModoVisualizacion();
};

function setTitulo() {
    const t = document.getElementById("titulo");

    if (isView) t.innerText = "👁 Ver Albarán";
    else if (albaraId) t.innerText = "✏️ Editar Albarán";
    else t.innerText = "➕ Nuevo Albarán";
}

/* ================= LOAD ================= */
async function cargarProveedores() {
    const res = await fetch(API_PROV, { headers: headers() });
    const data = await res.json();

    const select = document.getElementById("proveidor");
    select.innerHTML = `<option value="">Seleccionar</option>`;

    data.forEach(p => {
        select.innerHTML += `<option value="${p.id}">${p.nom || p.nombre}</option>`;
    });
}

async function cargarMaterias() {
    const res = await fetch(API_MP, { headers: headers() });
    materias = await res.json();
}

function cargarAlbara(id) {
    fetch(`${API}/${id}`, { headers: headers() })
        .then(r => r.json())
        .then(data => {

            document.getElementById("numeroAlbara").value = data.numeroAlbara;
            document.getElementById("dataEntrada").value = data.dataEntrada;
            document.getElementById("proveidor").value = data.proveidorId;

            lots = data.lots || [];

            renderLotes();
            aplicarModoVisualizacion();
        });
}

/* ================= VIEW MODE ================= */
function aplicarModoVisualizacion() {
    if (!isView) return;

    document.getElementById("numeroAlbara").disabled = true;
    document.getElementById("dataEntrada").disabled = true;
    document.getElementById("proveidor").disabled = true;

    document.getElementById("btnGuardar").style.display = "none";
    document.getElementById("btnAddLote").style.display = "none";
}

/* ================= LOTES ================= */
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

        if (isView) {

            container.innerHTML += `
                <div class="lote-row">
                    <div><b>Código:</b> ${l.loteCodigo || "-"}</div>
                    <div><b>Materia:</b> ${getNombreMateria(l.materiaPrimaId)}</div>
                    <div><b>Fecha:</b> ${l.dataConsumPreferent || "-"}</div>
                    <div><b>Cantidad:</b> ${l.quantitat || "-"}</div>
                    <div><b>Estado:</b> ${l.estat || "-"}</div>
                </div>
            `;

        } else {

            container.innerHTML += `
                <div class="lote-row">

                    <input value="${l.loteCodigo || ""}"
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

                    <input value="${l.quantitat || ""}"
                      onchange="lots[${i}].quantitat=this.value">

                    <select onchange="lots[${i}].estat=this.value">
                      <option value="DISPONIBLE" ${l.estat === "DISPONIBLE" ? "selected" : ""}>Disponible</option>
                      <option value="ABIERTO" ${l.estat === "ABIERTO" ? "selected" : ""}>Abierto</option>
                      <option value="ACABADO" ${l.estat === "ACABADO" ? "selected" : ""}>Acabado</option>
                    </select>

                    <button class="btn-remove-lote" onclick="removeLote(${i})">✖</button>

                </div>
            `;
        }
    });
}

function removeLote(i) {
    lots.splice(i, 1);
    renderLotes();
}

function getNombreMateria(id) {
    const m = materias.find(x => x.id == id);
    return m ? m.nombre : "-";
}

/* ================= VALIDACIÓN ================= */
function validarAlbara() {

    clearErrors();
    let valid = true;

    const numero = document.getElementById("numeroAlbara").value.trim();
    const fecha = document.getElementById("dataEntrada").value;
    const proveedor = document.getElementById("proveidor").value;

    if (!numero) {
        setError("numeroAlbara", "Campo obligatorio");
        valid = false;
    }

    if (!fecha) {
        setError("dataEntrada", "Campo obligatorio");
        valid = false;
    }

    if (!proveedor) {
        setError("proveidor", "Selecciona proveedor");
        valid = false;
    }

    if (lots.length === 0) {
        showToast("Añade al menos un lote", "error");
        valid = false;
    }

    lots.forEach((l, i) => {

        if (!l.loteCodigo)
            showToast(`Lote ${i+1}: código obligatorio`, "error");

        if (!l.materiaPrimaId)
            showToast(`Lote ${i+1}: materia obligatoria`, "error");

        if (!l.dataConsumPreferent)
            showToast(`Lote ${i+1}: fecha obligatoria`, "error");

        if (!l.quantitat)
            showToast(`Lote ${i+1}: cantidad obligatoria`, "error");
    });

    return valid;
}

/* ================= GUARDAR ================= */
function guardarAlbara() {

    if (!validarAlbara()) return;

    const dto = {
        numeroAlbara: document.getElementById("numeroAlbara").value,
        dataEntrada: document.getElementById("dataEntrada").value,
        proveidorId: document.getElementById("proveidor").value,
        lots: lots
    };

    const isEdit = !!albaraId;

    fetch(isEdit ? `${API}/${albaraId}` : API, {
        method: isEdit ? "PUT" : "POST",
        headers: headers(),
        body: JSON.stringify(dto)
    })
    .then(async r => {

        if (!r.ok) throw new Error(await r.text());

        showToast("Guardado correctamente", "success");

        setTimeout(() => {
            window.location.href = "/albaranes.html";
        }, 1200);
    })
    .catch(err => {
        console.error(err);
        showToast("Error al guardar", "error");
    });
}