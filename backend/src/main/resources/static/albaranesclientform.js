const API = "/api/albara-client";
const API_CLIENTS = "/api/clientes";
const API_PRODUCTOS = "/api/productos-finales";
const API_USUARIS = "/api/usuaris";

let lineas = [];
let clientes = [];
let productos = [];
let usuaris = [];
let usuariLogeado = null;

let albara = null;

const urlParams = new URLSearchParams(window.location.search);
const albaraId = urlParams.get("id");
const isView = urlParams.get("view") === "true";

function showToast(message, type = "success") {
    const container = document.getElementById("toast-container");

    const toast = document.createElement("div");
    toast.className = `toast ${type}`;
    toast.innerText = message;

    container.appendChild(toast);

    setTimeout(() => toast.remove(), 3000);
}
function headers() {
    return {
        "Authorization": "Bearer " + localStorage.getItem("token"),
        "Content-Type": "application/json"
    };
}

/* ================= INIT ================= */
window.onload = async () => {

    await cargarClientes();
    await cargarProductos();
    await cargarUsuaris();

    if (albaraId) {
        await cargarAlbara(albaraId);
    }

    aplicarModo();
};

/* ================= LOADERS (TE FALTABAN) ================= */

async function cargarClientes() {
    const r = await fetch(API_CLIENTS, {headers: headers()});
    clientes = await r.json();

    const sel = document.getElementById("client");
    sel.innerHTML = `<option value="">Seleccionar</option>`;

    clientes.forEach(c => {
        sel.innerHTML += `<option value="${c.id}">${c.nombre}</option>`;
    });
}

async function cargarProductos() {
    const r = await fetch(API_PRODUCTOS, {headers: headers()});
    productos = await r.json();
}

async function cargarUsuaris() {
    const r = await fetch(API_USUARIS, {headers: headers()});
    usuaris = await r.json();
}

/* ================= CARGAR ================= */
function cargarAlbara(id) {

    fetch(`${API}/${id}`, {headers: headers()})
            .then(r => r.json())
            .then(a => {

                albara = a;

                document.getElementById("client").value =
                        a.client?.id || "";

                document.getElementById("dataHora").value =
                        a.dataHora?.slice(0, 16);

                document.getElementById("estat").value =
                        a.estat || "PENDENT";

                // 🔥 si está entregado → abrir automáticamente en modo visualización
                if (a.estat === "LLIURAT") {

                    document.getElementById("btnGuardar").style.display = "none";
                    document.getElementById("btnAddLinea").style.display = "none";

                    ["client", "dataHora", "estat"].forEach(id => {
                        const el = document.getElementById(id);
                        if (el)
                            el.disabled = true;
                    });
                }

                lineas = (a.linies || []).map(l => ({
                        productoFinalId: l.productoFinal?.id || "",
                        quantitat: l.quantitat || 1,
                        usuariId: l.usuari?.id || ""
                    }));

                renderLineas();

                // 🔥 bloquear inputs de líneas también
                if (a.estat === "LLIURAT") {

                    document.querySelectorAll(
                            "#lineasContainer select, #lineasContainer input, #lineasContainer button"
                            ).forEach(el => el.disabled = true);
                }

                aplicarModo();
            });
}


/* ================= MODO ================= */
function aplicarModo() {

    const bloqueado = isView || albara?.estat === "LLIURAT";

    if (bloqueado) {

        document.getElementById("btnGuardar").style.display = "none";
        document.getElementById("btnAddLinea").style.display = "none";

        ["client", "dataHora", "estat"].forEach(id => {
            const el = document.getElementById(id);
            if (el)
                el.disabled = true;
        });

        document.querySelectorAll("#lineasContainer select, #lineasContainer input")
                .forEach(el => el.disabled = true);
    }
}

/* ================= LINEAS ================= */
function addLinea() {
    lineas.push({
        productoFinalId: "",
        quantitat: 1,
        usuariId: usuariLogeado?.id || ""
    });

    renderLineas();
}

function renderLineas() {

    const c = document.getElementById("lineasContainer");
    c.innerHTML = "";

    lineas.forEach((l, i) => {

        c.innerHTML += `
      <div class="linea-row">

        <select onchange="lineas[${i}].productoFinalId=this.value">
          <option value="">Producto</option>
          ${productos.map(p =>
                `<option value="${p.id}" ${p.id == l.productoFinalId ? "selected" : ""}>
              ${p.nombre}
            </option>`
        ).join("")}
        </select>

        <select onchange="lineas[${i}].usuariId=this.value">
          <option value="">Usuario</option>
          ${usuaris.map(u =>
                `<option value="${u.id}" ${u.id == l.usuariId ? "selected" : ""}>
              ${u.nombreCompleto}
            </option>`
        ).join("")}
        </select>

        <input type="number" min="1"
          value="${l.quantitat}"
          onchange="lineas[${i}].quantitat=this.value">

        ${isView ? "" : `
  <button class="btn-remove-lote" onclick="removeLinea(${i})">✕</button>
`}

      </div>
    `;
    });
}

function removeLinea(i) {
    lineas.splice(i, 1);
    renderLineas();
}

/* ================= GUARDAR ================= */
async function guardar() {

    const dto = {
        clientId: document.getElementById("client").value,
        dataHora: document.getElementById("dataHora").value,
        estat: document.getElementById("estat").value,
        linies: lineas
    };

    try {
        const res = await fetch(albaraId ? `${API}/${albaraId}` : API, {
            method: albaraId ? "PUT" : "POST",
            headers: headers(),
            body: JSON.stringify(dto)
        });

        if (!res.ok) {
            const err = await res.json().catch(() => ({}));
            const msg = err.message || "";

            if (msg.includes("lotes abiertos")) {
                showToast("No hay lotes abiertos disponibles", "error");
            } else if (msg.includes("albarán entregado")) {
                showToast("El albarán ya está entregado", "error");
            } else if (msg.includes("Cantidad inválida")) {
                showToast("Cantidad inválida", "error");
            } else {
                showToast(msg || "Error al guardar el albarán", "error");
            }

            return;
        }

        showToast("Albarán guardado correctamente", "success");

        setTimeout(() => {
            location.href = "/albaranesclient.html";
        }, 800);

    } catch (e) {
        showToast("Error de conexión con el servidor", "error");
    }
}