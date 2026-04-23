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

/* ================= TOAST ================= */
function showToast(msg, type="success") {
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

  if (albaraId) cargarAlbara(albaraId);
  else aplicarModo();
};

function aplicarModo() {
  if (isView) {
    document.getElementById("btnGuardar").style.display = "none";
    document.getElementById("btnAddLote").style.display = "none";
  }
}

/* ================= LOAD ================= */
async function cargarProveedores() {
  const r = await fetch(API_PROV, { headers: headers() });
  const data = await r.json();

  const s = document.getElementById("proveidor");
  s.innerHTML = `<option value="">Seleccionar</option>`;

  data.forEach(p => {
    s.innerHTML += `<option value="${p.id}">${p.nom || p.nombre}</option>`;
  });
}

async function cargarMaterias() {
  const r = await fetch(API_MP, { headers: headers() });
  materias = await r.json();
}

function cargarAlbara(id) {

  fetch(`${API}/${id}`, { headers: headers() })
    .then(r => r.json())
    .then(d => {

      document.getElementById("numeroAlbara").value = d.numeroAlbara;
      document.getElementById("dataEntrada").value = d.dataEntrada;
      document.getElementById("proveidor").value = d.proveidorId;

      // 🔥 NUEVO: mostrar creador
      document.getElementById("creatPerNom").value = d.creatPerNom || "-";

      lots = d.lots || [];
      renderLotes();
    });
}

/* ================= LOTES ================= */
function addLote() {
  lots.push({
    loteCodigo:"",
    materiaPrimaId:"",
    estat:"DISPONIBLE",
    dataConsumPreferent:"",
    quantitat:""
  });

  renderLotes();
}

function renderLotes() {

  const c = document.getElementById("lotesContainer");
  c.innerHTML = "";

  lots.forEach((l,i) => {

    c.innerHTML += `
      <div class="lote-row">

        <input value="${l.loteCodigo || ""}"
          onchange="lots[${i}].loteCodigo=this.value">

        <select onchange="lots[${i}].materiaPrimaId=this.value">
          <option value="">Materia</option>
          ${materias.map(m =>
            `<option value="${m.id}" ${m.id==l.materiaPrimaId?"selected":""}>
              ${m.nombre}
            </option>`).join("")}
        </select>

        <input type="date"
          value="${l.dataConsumPreferent || ""}"
          onchange="lots[${i}].dataConsumPreferent=this.value">

        <input value="${l.quantitat || ""}"
          onchange="lots[${i}].quantitat=this.value">

        <select onchange="lots[${i}].estat=this.value">
          <option value="DISPONIBLE">Disponible</option>
          <option value="ABIERTO">Abierto</option>
          <option value="ACABADO">Acabado</option>
        </select>

        <button class="btn-delete" onclick="removeLote(${i})">✖</button>

      </div>
    `;
  });
}

function removeLote(i){
  lots.splice(i,1);
  renderLotes();
}

/* ================= VALIDAR ================= */
function validar(){

  if(!document.getElementById("numeroAlbara").value){
    showToast("Número obligatorio","error");
    return false;
  }

  if(lots.length === 0){
    showToast("Añade al menos un lote","error");
    return false;
  }

  return true;
}

/* ================= GUARDAR ================= */
function guardarAlbara(){

  if(!validar()) return;

  const dto = {
    numeroAlbara: numeroAlbara.value,
    dataEntrada: dataEntrada.value,
    proveidorId: proveidor.value,
    lots
  };

  fetch(albaraId?`${API}/${albaraId}`:API,{
    method: albaraId?"PUT":"POST",
    headers: headers(),
    body: JSON.stringify(dto)
  })
  .then(r=>{

    if(!r.ok) throw new Error();

    showToast("Guardado correcto");
    setTimeout(()=>location.href="/albaranes.html",1000);
  })
  .catch(()=>showToast("Error guardando","error"));
}