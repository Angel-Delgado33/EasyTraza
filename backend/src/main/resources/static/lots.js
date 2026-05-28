const API = "/api/lots";

function getToken() {
    return localStorage.getItem("token");
}

const urlParams = new URLSearchParams(window.location.search);

const liniaId = urlParams.get("liniaId");
const lotId = urlParams.get("lotId");

function headers() {
    return {
        "Authorization": "Bearer " + getToken(),
        "Content-Type": "application/json"
    };
}

/* ================= STATE ================= */
let lotsCache = [];
let filteredLots = [];
let materiasCache = [];

let sortField = null;
let sortDir = "asc";

let selectedMateriaId = null;

let pendingChange = null;

/* ================= INIT ================= */
window.onload = () => {

    cargarMaterias();
    cargarLots();

    document.getElementById("filterCodigo")
            .addEventListener("input", applyFilters);

    document.getElementById("filterEstado")
            .addEventListener("change", applyFilters);

    const input = document.getElementById("filterMateriaInput");

    input.addEventListener("input", (e) => {

        if (!e.target.value) {
            selectedMateriaId = null;
            applyFilters();
        }

        filterMateriasDropdown();
    });
};

/* ================= LOAD ================= */
function cargarLots() {

    let url = API;

    if (liniaId) {
        url = `${API}/linia/${liniaId}`;
    }

    fetch(url, {headers: headers()})
            .then(r => r.json())
            .then(data => {

                lotsCache = data;
                filteredLots = data;

                renderTable();
            });
}

function cargarMaterias() {

    fetch("/api/materias-primas", {headers: headers()})
            .then(r => r.json())
            .then(data => {
                materiasCache = data;
            });
}

/* ================= FILTERS ================= */
function applyFilters() {

    const codigo =
            document.getElementById("filterCodigo")
            .value.toLowerCase();

    const estado =
            document.getElementById("filterEstado").value;

    filteredLots = lotsCache.filter(l => {

        const matchCodigo =
                l.loteCodigo.toLowerCase().includes(codigo);

        const matchEstado =
                !estado || l.estat === estado;

        const matchMateria =
                !selectedMateriaId ||
                l.materiaPrimaId == selectedMateriaId;

        return matchCodigo && matchEstado && matchMateria;
    });

    renderTable();
}

/* ================= MATERIA AUTOCOMPLETE ================= */
function filterMateriasDropdown() {

    const input =
            document.getElementById("filterMateriaInput")
            .value.toLowerCase();

    const dropdown =
            document.getElementById("materiaDropdown");

    dropdown.innerHTML = "";

    if (!input) {
        dropdown.classList.add("hidden");
        return;
    }

    const results = materiasCache.filter(m =>
        m.nombre.toLowerCase().includes(input)
    );

    results.forEach(m => {

        const div = document.createElement("div");

        div.className = "dropdown-item";
        div.innerText = m.nombre;

        div.onclick = () => {

            selectedMateriaId = m.id;

            document.getElementById("filterMateriaInput")
                    .value = m.nombre;

            dropdown.classList.add("hidden");

            applyFilters();
        };

        dropdown.appendChild(div);
    });

    dropdown.classList.remove("hidden");
}

/* ================= TABLE ================= */
function renderTable() {

    const tbody = document.getElementById("tablaLots");

    tbody.innerHTML = "";

    let data = [...filteredLots];

    if (sortField) {

        data.sort((a, b) => {

            let v1 = a[sortField];
            let v2 = b[sortField];

            if (typeof v1 === "string")
                v1 = v1.toLowerCase();

            if (typeof v2 === "string")
                v2 = v2.toLowerCase();

            if (v1 < v2)
                return sortDir === "asc" ? -1 : 1;

            if (v1 > v2)
                return sortDir === "asc" ? 1 : -1;

            return 0;
        });
    }

    data.forEach(l => {

        tbody.innerHTML += `
        <tr>

            <td>${l.loteCodigo}</td>

            <td>${l.materiaPrimaNombre}</td>

            <td>${l.quantitat}</td>

            <td>${l.dataConsumPreferent ?? "-"}</td>

            <td>${renderEstado(l)}</td>

            <td>

                <button onclick="verAlbara(${l.albaraId})">
                    Ver albarán
                </button>

                <button onclick="verLinies(${l.loteId})">
                    Líneas producción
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

/* ================= HEADER ICONS ================= */
function updateHeaderIcons() {

    const fields = [
        "loteCodigo",
        "materiaPrimaNombre",
        "dataConsumPreferent",
        "estat"
    ];

    fields.forEach(f => {

        const el =
                document.getElementById("icon-" + f);

        if (!el)
            return;

        if (sortField !== f) {
            el.innerText = "";
        } else {
            el.innerText =
                    sortDir === "asc"
                    ? "↑"
                    : "↓";
        }
    });
}

/* ================= ESTADO ================= */
function renderEstado(l) {

    if (l.estat === "ACABADO") {

        return `
        <span class="badge acabado">
            ACABADO
        </span>
        `;
    }

    return `
    <select onchange="cambiarEstado(${l.loteId}, this.value)">

      <option value="ABIERTO"
        ${l.estat === "ABIERTO" ? "selected" : ""}>
        ABIERTO
      </option>

      <option value="DISPONIBLE"
        ${l.estat === "DISPONIBLE" ? "selected" : ""}>
        DISPONIBLE
      </option>

      <option value="ACABADO">
        ACABADO
      </option>

    </select>
    `;
}

/* ================= STATE ================= */
function cambiarEstado(id, estat) {

    fetch(`${API}/${id}/estat?estat=${estat}`, {
        method: "PATCH",
        headers: headers()
    })
            .then(r => r.json())
            .then(res => {

                if (res.conflicto) {

                    openEstadoModal(() => {

                        fetch(
                                `${API}/${id}/estat?estat=${estat}&forzar=true`,
                                {
                                    method: "PATCH",
                                    headers: headers()
                                }
                        )
                                .then(r => r.json())
                                .then(() => cargarLots());
                    });

                    return;
                }

                cargarLots();
            })
            .catch(err => {

                console.error(
                        "Error cambiando estado:",
                        err.message
                        );

                showToast(err.message, "error");
            });
}

/* ================= RESET MATERIA ================= */
function clearMateria() {

    selectedMateriaId = null;

    document.getElementById("filterMateriaInput").value = "";

    document.getElementById("materiaDropdown")
            .classList.add("hidden");

    applyFilters();
}

/* ================= ALBARÁN ================= */
function verAlbara(id) {

    window.location.href =
            `/albaranform.html?id=${id}&view=true`;
}

/* ================= VER LINEAS ================= */
function verLinies(lotId) {

    window.location.href =
            `/liniesproduccio.html?lotId=${lotId}`;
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

/* ================= MODAL ================= */
function openEstadoModal(onConfirm) {

    pendingChange = onConfirm;

    const modal =
            document.getElementById("estadoModal");

    modal.classList.remove("hidden");

    document.getElementById("confirmEstadoYes").onclick = () => {

        modal.classList.add("hidden");

        pendingChange?.();

        pendingChange = null;
    };

    document.getElementById("confirmEstadoNo").onclick = () => {

        modal.classList.add("hidden");

        pendingChange = null;

        cargarLots();
    };
}