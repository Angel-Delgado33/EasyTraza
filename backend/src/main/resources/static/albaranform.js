const API = "/api/albaranes";
const API_PROV = "/api/proveedores";
const API_MP = "/api/materias-primas";
const API_OCR = "/api/ocr/albaran/parse";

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

/* ================= TOAST ================= */
function showToast(msg, type = "success") {

    const c = document.getElementById("toast-container");

    const t = document.createElement("div");
    t.className = `toast ${type}`;
    t.innerText = msg;

    c.appendChild(t);

    setTimeout(() => t.remove(), 3000);
}

/* ================= INIT ================= */
window.onload = async () => {

    await cargarMaterias();
    await cargarProveedores();

    if (albaraId) {

        document.getElementById("creadoPorGroup").style.display = "block";

        await cargarAlbara(albaraId);

    } else {

        document.getElementById("creadoPorGroup").style.display = "none";
    }

    aplicarModo();
};

/* ================= MODO ================= */
function aplicarModo() {

    if (!isView) return;

    document.getElementById("btnGuardar").style.display = "none";
    document.getElementById("btnAddLote").style.display = "none";

    [
        "numeroAlbara",
        "dataEntrada",
        "proveidor",
        "ocrFile"
    ].forEach(id => {

        const el = document.getElementById(id);

        if (el) {
            el.disabled = true;
        }
    });

    document.querySelectorAll(
        "#lotesContainer input, #lotesContainer select"
    ).forEach(el => el.disabled = true);
}

/* ================= PROVEEDORES ================= */
async function cargarProveedores() {

    const r = await fetch(API_PROV, {
        headers: headers()
    });

    const data = await r.json();

    const s = document.getElementById("proveidor");

    s.innerHTML = `<option value="">Seleccionar</option>`;

    data.forEach(p => {

        s.innerHTML += `
            <option value="${p.id}">
                ${p.nombre}
            </option>
        `;
    });
}

/* ================= MATERIAS ================= */
async function cargarMaterias() {

    const r = await fetch(API_MP, {
        headers: headers()
    });

    materias = await r.json();
}

/* ================= CARGAR ALBARÁN ================= */
async function cargarAlbara(id) {

    const r = await fetch(`${API}/${id}`, {
        headers: headers()
    });

    const d = await r.json();

    numeroAlbara.value = d.numeroAlbara || "";

    dataEntrada.value = d.dataEntrada || "";

    proveidor.value = d.proveidorId || "";

    creatPerNom.value = d.creatPerNom || "-";

    // 🔥 NORMALIZAR
    lots = (d.lots || []).map(l => ({
        id: l.id || null,

        loteCodigo: l.loteCodigo || "",

        materiaPrimaId: l.materiaPrimaId ?? null,

        estat: l.estat || "DISPONIBLE",

        dataConsumPreferent: l.dataConsumPreferent || "",

        quantitat: l.quantitat || ""
    }));

    renderLotes();
}

/* ================= OCR ================= */
async function procesarOCR() {

    const fileInput = document.getElementById("ocrFile");

    if (!fileInput.files.length) {

        showToast("Selecciona una imagen", "error");
        return;
    }

    const formData = new FormData();

    formData.append("file", fileInput.files[0]);

    try {

        const res = await fetch(API_OCR, {
            method: "POST",
            headers: {
                "Authorization": "Bearer " + getToken()
            },
            body: formData
        });

        if (!res.ok) {
            throw new Error();
        }

        const data = await res.json();

        if (data.numeroAlbara) {
            numeroAlbara.value = data.numeroAlbara;
        }

        if (data.dataEntrada) {
            dataEntrada.value = data.dataEntrada;
        }

        if (data.proveidorId) {
            proveidor.value = data.proveidorId;
        }

        if (data.lots?.length > 0) {

            lots = data.lots.map(l => ({
                loteCodigo: l.loteCodigo || "",
                materiaPrimaId: l.materiaPrimaId ?? null,
                estat: l.estat || "DISPONIBLE",
                dataConsumPreferent: l.dataConsumPreferent || "",
                quantitat: l.quantitat || ""
            }));

            renderLotes();
        }

        showToast("OCR procesado correctamente");

    } catch {

        showToast("Error en OCR", "error");
    }
}

/* ================= LOTES ================= */
function addLote() {

    lots.push({
        loteCodigo: "",
        materiaPrimaId: null,
        estat: "DISPONIBLE",
        dataConsumPreferent: "",
        quantitat: ""
    });

    renderLotes();
}

function renderLotes() {

    const c = document.getElementById("lotesContainer");

    c.innerHTML = "";

    const isEdit = !!albaraId;

    lots.forEach((l, i) => {

        c.innerHTML += `
            <div class="lote-row">

                <input
                    value="${l.loteCodigo}"
                    onchange="lots[${i}].loteCodigo=this.value"
                >

                <select
                    onchange="lots[${i}].materiaPrimaId=this.value ? Number(this.value) : null"
                >
                    <option value="">Materia</option>

                    ${materias.map(m => `
                        <option
                            value="${m.id}"
                            ${m.id == l.materiaPrimaId ? "selected" : ""}
                        >
                            ${m.nombre}
                        </option>
                    `).join("")}
                </select>

                <input
                    type="date"
                    value="${l.dataConsumPreferent}"
                    onchange="lots[${i}].dataConsumPreferent=this.value"
                >

                <input
                    type="number"
                    min="0"
                    value="${l.quantitat}"
                    onchange="lots[${i}].quantitat=Number(this.value)"
                >

                ${
                    isEdit
                    ? `
                        <select disabled>
                            <option ${l.estat === "DISPONIBLE" ? "selected" : ""}>
                                Disponible
                            </option>

                            <option ${l.estat === "ABIERTO" ? "selected" : ""}>
                                Abierto
                            </option>

                            <option ${l.estat === "ACABADO" ? "selected" : ""}>
                                Acabado
                            </option>
                        </select>
                    `
                    : `
                        <select onchange="lots[${i}].estat=this.value">

                            <option
                                value="DISPONIBLE"
                                ${l.estat === "DISPONIBLE" ? "selected" : ""}
                            >
                                Disponible
                            </option>

                            <option
                                value="ABIERTO"
                                ${l.estat === "ABIERTO" ? "selected" : ""}
                            >
                                Abierto
                            </option>

                            <option
                                value="ACABADO"
                                ${l.estat === "ACABADO" ? "selected" : ""}
                            >
                                Acabado
                            </option>

                        </select>
                    `
                }

                ${
                    isView
                    ? ""
                    : `
                        <button
                            class="btn-remove-lote"
                            onclick="removeLote(${i})"
                        >
                            ✕
                        </button>
                    `
                }

            </div>
        `;
    });
}

function removeLote(i) {

    lots.splice(i, 1);

    renderLotes();
}

/* ================= VALIDAR ================= */
function validar() {

    if (!numeroAlbara.value) {

        showToast("Número obligatorio", "error");
        return false;
    }

    if (lots.length === 0) {

        showToast("Añade al menos un lote", "error");
        return false;
    }

    return true;
}

/* ================= GUARDAR ================= */
function guardarAlbara() {

    if (!validar()) return;

    const dto = {

        numeroAlbara: numeroAlbara.value,

        dataEntrada: dataEntrada.value,

        proveidorId: proveidor.value
            ? Number(proveidor.value)
            : null,

        lots
    };

    fetch(albaraId ? `${API}/${albaraId}` : API, {

        method: albaraId ? "PUT" : "POST",

        headers: headers(),

        body: JSON.stringify(dto)

    })
    .then(r => {

        if (!r.ok) {
            throw new Error();
        }

        showToast("Guardado correcto");

        setTimeout(() => {
            location.href = "/albaranes.html";
        }, 1000);
    })
    .catch(() => {
        showToast("Error guardando", "error");
    });
}