const API = "/api/albara-client/linies";

const urlParams = new URLSearchParams(window.location.search);

const lotId = urlParams.get("lotId");

/* ================= STATE ================= */

let cache = [];
let filtered = [];

let sortField = null;
let sortDir = "asc";

/* ================= HEADERS ================= */

function headers() {
  return {
    "Authorization": "Bearer " + localStorage.getItem("token"),
    "Content-Type": "application/json"
  };
}

/* ================= INIT ================= */

window.onload = () => {

  cargar();

  document
    .getElementById("filterProducto")
    .addEventListener("input", applyFilters);

  document
    .getElementById("filterUsuari")
    .addEventListener("input", applyFilters);
};

/* ================= LOAD ================= */

function cargar() {

  let url = API;

  // 🔥 SOLO LÍNEAS RELACIONADAS CON EL LOTE
  if (lotId) {
    url = `${API}/lot/${lotId}`;
  }

  fetch(url, { headers: headers() })
    .then(r => {

      if (!r.ok) {
        throw new Error("Error cargando líneas");
      }

      return r.json();
    })
    .then(data => {

      cache = data;
      filtered = data;

      renderTable();
    })
    .catch(err => {

      console.error(err);

      showToast("Error cargando líneas", "error");
    });
}

/* ================= FILTERS ================= */

function applyFilters() {

  const producto =
    document.getElementById("filterProducto")
      .value
      .toLowerCase();

  const usuari =
    document.getElementById("filterUsuari")
      .value
      .toLowerCase();

  filtered = cache.filter(l => {

    const matchProducto =
      (l.productoFinal?.nombre || "")
        .toLowerCase()
        .includes(producto);

    const matchUsuari =
      (l.usuari?.nombreCompleto || "")
        .toLowerCase()
        .includes(usuari);

    return matchProducto && matchUsuari;
  });

  renderTable();
}

/* ================= TABLE ================= */

function renderTable() {

  const tbody = document.getElementById("tablaLinies");

  tbody.innerHTML = "";

  let data = [...filtered];

  /* ===== SORT ===== */

  if (sortField) {

    data.sort((a, b) => {

      let v1 = getValue(a, sortField);
      let v2 = getValue(b, sortField);

      if (typeof v1 === "string") {
        v1 = v1.toLowerCase();
      }

      if (typeof v2 === "string") {
        v2 = v2.toLowerCase();
      }

      if (v1 < v2) {
        return sortDir === "asc" ? -1 : 1;
      }

      if (v1 > v2) {
        return sortDir === "asc" ? 1 : -1;
      }

      return 0;
    });
  }

  /* ===== RENDER ===== */

  if (data.length === 0) {

    tbody.innerHTML = `
      <tr>
        <td colspan="6" class="empty">
          No hay líneas de producción relacionadas
        </td>
      </tr>
    `;

    return;
  }

  data.forEach(l => {

    tbody.innerHTML += `
      <tr>

        <td>
          ${l.id ?? "-"}
        </td>

        <td>
          ${l.productoFinal?.nombre ?? "-"}
        </td>

        <td>
          ${l.quantitat ?? "-"}
        </td>

        <td>
          ${l.usuari?.nombreCompleto ?? "-"}
        </td>

        <td>
          #${l.albaraClientId ?? "-"}
        </td>

        <td class="actions">

          <button onclick="verAlbara(${l.albaraClientId})">
            📄 Albarán
          </button>

          <button onclick="verLots(${l.id})">
            📦 Lotes
          </button>

        </td>

      </tr>
    `;
  });

  updateHeaderIcons();
}

/* ================= SORT ================= */

function ordenarPor(field) {

  if (sortField === field) {

    sortDir =
      sortDir === "asc"
      ? "desc"
      : "asc";

  } else {

    sortField = field;
    sortDir = "asc";
  }

  renderTable();
}

function getValue(obj, field) {

  switch (field) {

    case "productoFinalNombre":
      return obj.productoFinal?.nombre || "";

    case "usuariNombre":
      return obj.usuari?.nombreCompleto || "";

    default:
      return obj[field];
  }
}

/* ================= HEADER ICONS ================= */

function updateHeaderIcons() {

  [
    "id",
    "productoFinalNombre",
    "usuariNombre"
  ].forEach(f => {

    const el =
      document.getElementById("icon-" + f);

    if (!el) {
      return;
    }

    el.innerText =
      sortField === f
      ? (sortDir === "asc" ? "↑" : "↓")
      : "";
  });
}

/* ================= ACTIONS ================= */

function verAlbara(id) {

  window.location.href =
    `/albaranesclientform.html?id=${id}&view=true`;
}

function verLots(id) {

  window.location.href =
    `/lots.html?liniaId=${id}`;
}

/* ================= TOAST ================= */

function showToast(msg, type = "success") {

  const c =
    document.getElementById("toast-container");

  if (!c) {
    return;
  }

  const t = document.createElement("div");

  t.className = `toast ${type}`;
  t.innerText = msg;

  c.appendChild(t);

  setTimeout(() => t.remove(), 3000);
}