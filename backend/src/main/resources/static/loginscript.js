const API = "/usuaris";
const ROLES = ["TREBALLADOR", "ADMIN"];

let modoEliminar = false;

/* =========================
 CARGAR USUARIOS
 ========================= */
async function cargarUsuarios() {
    const res = await fetch(API);
    const usuarios = await res.json();

    const container = document.getElementById("profiles");
    container.innerHTML = "";

    usuarios.forEach(u => {

        const inicial = u.nombreCompleto.charAt(0).toUpperCase();

        const card = document.createElement("div");
        card.classList.add("profile");

        if (modoEliminar) {
            card.classList.add("delete-mode");
        }

        card.innerHTML = `
            <div class="avatar">${inicial}</div>
            <p>${u.nombreCompleto}</p>
            <small>${u.rol}</small>
        `;

        card.onclick = () => {
            if (modoEliminar) {
                abrirModalEliminar(u);
            } else {
                login(u);
            }
        };

        container.appendChild(card);
    });

    // Crear perfil
    const createCard = document.createElement("div");
    createCard.classList.add("profile", "create");

    createCard.innerHTML = `
        <div class="avatar">+</div>
        <p>Crear perfil</p>
    `;

    createCard.onclick = () => abrirModalCrearUsuario();

    container.appendChild(createCard);

    crearBotonEliminar();
}

/* =========================
 LOGIN
 ========================= */
function login(user) {
    localStorage.setItem("usuario", JSON.stringify(user));
    window.location.href = "home.html";
}

/* =========================
 MODAL CREAR USUARIO
 ========================= */
function abrirModalCrearUsuario() {

    const modal = document.createElement("div");
    modal.classList.add("modal");

    modal.innerHTML = `
        <div class="modal-content">
            <h2>Crear usuario</h2>

            <input type="text" id="nombre" placeholder="Nombre completo" />

            <select id="rol">
                ${ROLES.map(r => `<option value="${r}">${r}</option>`).join("")}
            </select>

            <div class="modal-buttons">
                <button id="cancelar">Cancelar</button>
                <button id="crear" class="primary">Crear</button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    document.getElementById("cancelar").onclick = () => {
        modal.remove();
    };

    document.getElementById("crear").onclick = () => {

        const nombre = document.getElementById("nombre").value;
        const rol = document.getElementById("rol").value;

        if (!nombre) return;

        fetch(API, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                nombreCompleto: nombre,
                rol: rol
            })
        })
        .then(() => {
            modal.remove();
            cargarUsuarios();
        });
    };
}

/* =========================
 MODO ELIMINAR BOTÓN
 ========================= */
function crearBotonEliminar() {

    let btn = document.getElementById("deleteBtn");

    if (!btn) {
        btn = document.createElement("button");
        btn.id = "deleteBtn";
        btn.classList.add("delete-mode-btn");
        document.body.appendChild(btn);
    }

    btn.textContent = modoEliminar ? "Cancelar eliminación" : "Eliminar perfiles";

    btn.onclick = () => {
        modoEliminar = !modoEliminar;
        cargarUsuarios();
        crearBotonEliminar();
    };
}

/* =========================
 MODAL ELIMINAR
 ========================= */
function abrirModalEliminar(usuario) {

    const modal = document.createElement("div");
    modal.classList.add("modal");

    modal.innerHTML = `
        <div class="modal-content delete-modal">
            <h2>Eliminar usuario</h2>

            <p>¿Seguro que quieres eliminar a:</p>
            <h3>${usuario.nombreCompleto}</h3>

            <div class="modal-buttons">
                <button id="cancelarEliminar">Cancelar</button>
                <button id="confirmarEliminar" class="danger">Eliminar</button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    document.getElementById("cancelarEliminar").onclick = () => {
        modal.remove();
    };

    document.getElementById("confirmarEliminar").onclick = () => {

        fetch(`${API}/${usuario.id}`, {
            method: "DELETE"
        })
        .then(res => {
            if (!res.ok) throw new Error("Error eliminando");

            modal.remove();
            modoEliminar = false;

            cargarUsuarios();
            crearBotonEliminar();
        })
        .catch(console.error);
    };
}

/* =========================
 INICIO
 ========================= */
cargarUsuarios();