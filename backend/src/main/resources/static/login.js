const API = "/auth/users";
const AUTH_API = "/auth/login";
const FORGOT_API = "/api/usuaris/forgot-password";

let usuariosCache = [];

/* =========================
   INIT
========================= */
cargarUsuarios();

/* =========================
   CARGAR USUARIOS
========================= */
async function cargarUsuarios() {
    const res = await fetch(API);
    usuariosCache = await res.json();

    const container = document.getElementById("profiles");
    container.innerHTML = "";

    usuariosCache.forEach(u => {

        const card = document.createElement("div");
        card.classList.add("profile");

        const inicial = u.nombreCompleto.charAt(0).toUpperCase();

        card.innerHTML = `
            <div class="avatar">${inicial}</div>
            <p>${u.nombreCompleto}</p>
        `;

        card.onclick = () => abrirModalCard(u);

        container.appendChild(card);
    });
}

/* =========================
   LOGIN CON TARJETA
========================= */
function abrirModalCard(usuario) {

    const modal = document.createElement("div");
    modal.classList.add("modal");

    modal.innerHTML = `
        <div class="modal-content">
            <h2>Acceder</h2>
            <p>${usuario.nombreCompleto}</p>

            <input type="password" id="password-card" placeholder="Contraseña">

            <div class="modal-buttons">
                <button id="cancel-card">Cancelar</button>
                <button id="enter-card" class="primary">Entrar</button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    document.getElementById("cancel-card").onclick = () => modal.remove();

    document.getElementById("enter-card").onclick = async () => {

        const password = document.getElementById("password-card").value;

        if (!password) {
            alert("Introduce la contraseña");
            return;
        }

        const res = await fetch(AUTH_API, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                email: usuario.email,
                password: password
            })
        });

        if (!res.ok) {
            alert("Contraseña incorrecta");
            return;
        }

        const data = await res.json();

        localStorage.setItem("token", data.token);
        localStorage.setItem("usuario", JSON.stringify(data.user));

        modal.remove();
        window.location.href = "/estadistiques.html";
    };
}

/* =========================
   LOGIN MANUAL
========================= */
document.getElementById("manualLoginBtn").onclick = () => {

    const modal = document.createElement("div");
    modal.classList.add("modal");

    modal.innerHTML = `
        <div class="modal-content">
            <h2>Login manual</h2>

            <input type="email" id="email-manual" placeholder="Email">
            <input type="password" id="password-manual" placeholder="Contraseña">

            <div class="modal-buttons">
                <button id="cancel-manual">Cancelar</button>
                <button id="enter-manual" class="primary">Entrar</button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    document.getElementById("cancel-manual").onclick = () => modal.remove();

    document.getElementById("enter-manual").onclick = async () => {

        const email = document.getElementById("email-manual").value;
        const password = document.getElementById("password-manual").value;

        if (!email || !password) {
            alert("Rellena todos los campos");
            return;
        }

        const res = await fetch(AUTH_API, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, password })
        });

        if (!res.ok) {
            alert("Login incorrecto");
            return;
        }

        const data = await res.json();

        localStorage.setItem("token", data.token);
        localStorage.setItem("usuario", JSON.stringify(data.user));

        modal.remove();
        window.location.href = "/home.html";
    };
};



document.getElementById("forgotPasswordBtn").onclick = () => {

    const modal = document.createElement("div");
    modal.classList.add("modal");

    modal.innerHTML = `
        <div class="modal-content">
            <h2>Recuperar contraseña</h2>

            <input type="email" id="forgot-email" placeholder="Introduce tu email">

            <div class="modal-buttons">
                <button id="cancel-forgot">Cancelar</button>
                <button id="send-forgot" class="primary">Enviar enlace</button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    document.getElementById("cancel-forgot").onclick = () => modal.remove();

    document.getElementById("send-forgot").onclick = async () => {

        const email = document.getElementById("forgot-email").value;

        if (!email) {
            alert("Introduce un email");
            return;
        }

        const res = await fetch(FORGOT_API, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email })
        });

        if (res.ok) {
            alert("Si el email existe, recibirás un enlace");
            modal.remove();
        } else {
            alert("Error al enviar el correo");
        }
    };
};