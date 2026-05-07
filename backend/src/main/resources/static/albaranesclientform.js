const API = "/api/albara-client";
const API_CLIENTS = "/api/clientes";
const API_PRODUCTOS = "/api/productos-finales";
const API_USUARIS = "/api/usuaris";

let lineas = [];
let clientes = [];
let productos = [];
let usuaris = [];
let usuariLogeado = null;

const urlParams = new URLSearchParams(window.location.search);
const albaraId = urlParams.get("id");
const isView = urlParams.get("view") === "true";

function headers() {
    return {
        "Authorization": "Bearer " + localStorage.getItem("token"),
        "Content-Type": "application/json"
    };
}

/* ================= TOKEN ================= */
function getUserFromToken() {
    const token = localStorage.getItem("token");
    if (!token) return null;

    const payload = JSON.parse(atob(token.split(".")[1]));
    return payload.sub;
}

/* ================= INIT ================= */
window.onload = async () => {

    await cargarClientes();
    await cargarProductos();
    await cargarUsuaris();

    if (albaraId) {
        document.getElementById("clientGroup").style.display = "block";
        cargarAlbara(albaraId);
    }

    aplicarModo();
};

/* ================= MODO ================= */
function aplicarModo() {
    if (isView) {
        document.getElementById("btnGuardar").style.display = "none";
        document.getElementById("btnAddLinea").style.display = "none";
    }
}

/* ================= CLIENTES ================= */
async function cargarClientes() {
    const r = await fetch(API_CLIENTS, { headers: headers() });
    clientes = await r.json();

    const sel = document.getElementById("client");
    sel.innerHTML = `<option value="">Seleccionar</option>`;

    clientes.forEach(c => {
        sel.innerHTML += `<option value="${c.id}">${c.nombre}</option>`;
    });
}

/* ================= PRODUCTOS ================= */
async function cargarProductos() {
    const r = await fetch(API_PRODUCTOS, { headers: headers() });
    productos = await r.json();
}

/* ================= USUARIOS ================= */
async function cargarUsuaris() {
    const r = await fetch(API_USUARIS, { headers: headers() });
    usuaris = await r.json();

    const email = getUserFromToken();
    usuariLogeado = usuaris.find(u => u.email === email);
}

/* ================= CARGAR ================= */
function cargarAlbara(id) {

    fetch(`${API}/${id}`, { headers: headers() })
        .then(r => r.json())
        .then(a => {

            document.getElementById("client").value = a.client?.id || "";
            document.getElementById("dataHora").value = a.dataHora?.slice(0, 16);

            lineas = (a.linies || []).map(l => ({
                productoFinalId: l.productoFinal?.id || "",
                quantitat: l.quantitat || 1,
                usuariId: l.usuari?.id || ""
            }));

            renderLineas();
            aplicarModo();
        });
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

        <!-- PRODUCTO -->
        <select ${isView ? "disabled" : ""} 
            onchange="lineas[${i}].productoFinalId=this.value">
          <option value="">Producto</option>
          ${productos.map(p =>
            `<option value="${p.id}" ${p.id == l.productoFinalId ? "selected" : ""}>
              ${p.nombre}
            </option>`
        ).join("")}
        </select>

        <!-- USUARIO -->
        <select ${isView ? "disabled" : ""} 
            onchange="lineas[${i}].usuariId=this.value">
          <option value="">Usuario</option>
          ${usuaris.map(u =>
            `<option value="${u.id}" ${u.id == l.usuariId ? "selected" : ""}>
              ${u.nombreCompleto}
            </option>`
        ).join("")}
        </select>

        <!-- CANTIDAD -->
        <input type="number"
          min="1"
          value="${l.quantitat}"
          ${isView ? "disabled" : ""}
          onchange="lineas[${i}].quantitat=this.value">

        ${isView ? "" : `<button onclick="removeLinea(${i})">✕</button>`}

      </div>
    `;
    });
}

function removeLinea(i) {
    lineas.splice(i, 1);
    renderLineas();
}

/* ================= VALIDAR ================= */
function validar() {

    if (!document.getElementById("client").value) {
        alert("Selecciona un cliente");
        return false;
    }

    if (lineas.length === 0) {
        alert("Añade al menos una línea");
        return false;
    }

    for (let l of lineas) {
        if (!l.productoFinalId) {
            alert("Selecciona producto en todas las líneas");
            return false;
        }
        if (!l.usuariId) {
            alert("Selecciona usuario en todas las líneas");
            return false;
        }
    }

    return true;
}

/* ================= GUARDAR ================= */
function guardar() {

    if (!validar()) return;

    const dto = {
        clientId: document.getElementById("client").value,
        dataHora: document.getElementById("dataHora").value,
        linies: lineas
    };

    fetch(albaraId ? `${API}/${albaraId}` : API, {
        method: albaraId ? "PUT" : "POST",
        headers: headers(),
        body: JSON.stringify(dto)
    })
    .then(r => {
        if (!r.ok) throw new Error();
        location.href = "/albaranesclient.html";
    });
}