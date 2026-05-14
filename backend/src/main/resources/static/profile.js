const API = "/api/usuaris";

function getToken() {
  return localStorage.getItem("token");
}

function headers() {
  return {
    "Authorization": "Bearer " + getToken(),
    "Content-Type": "application/json"
  };
}

// =======================
// VALIDADORES
// =======================
function validarEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

function validarTexto(texto) {
  return texto && texto.trim().length >= 2;
}

// =======================
// CARGAR PERFIL
// =======================
async function loadProfile() {
  const res = await fetch(API + "/me", {
    headers: headers()
  });

  const data = await res.json();

  document.getElementById("nombre").value = data.nombreCompleto;
  document.getElementById("email").value = data.email;
  document.getElementById("rol").value = data.rol;
}

loadProfile();

// =======================
// EDITAR PERFIL (VALIDADO)
// =======================
async function guardarPerfil() {

  const nombre = document.getElementById("nombre").value.trim();
  const email = document.getElementById("email").value.trim();

  if (!validarTexto(nombre)) {
    showToast("El nombre es obligatorio (mínimo 2 caracteres)", "error");
    return;
  }

  if (!validarEmail(email)) {
    showToast("Email inválido", "error");
    return;
  }

  const body = {
    nombreCompleto: nombre,
    email
  };

  try {
    const res = await fetch(API + "/me", {
      method: "PUT",
      headers: headers(),
      body: JSON.stringify(body)
    });

    if (res.ok) {
      showToast("Perfil actualizado correctamente", "success");
    } else {
      showToast("Error al actualizar perfil", "error");
    }

  } catch (e) {
    showToast("Error de conexión", "error");
  }
}

// =======================
// CAMBIAR PASSWORD (VALIDADO)
// =======================
async function cambiarPassword() {

  const oldPassword = document.getElementById("oldPassword").value;
  const newPassword = document.getElementById("newPassword").value;
  const confirmPassword = document.getElementById("confirmPassword").value;

  if (!oldPassword || !newPassword || !confirmPassword) {
    showToast("Rellena todos los campos", "error");
    return;
  }

  if (newPassword !== confirmPassword) {
    showToast("Las contraseñas no coinciden", "error");
    return;
  }

  const body = {
    oldPassword,
    newPassword
  };

  try {
    const res = await fetch(API + "/me/change-password", {
      method: "POST",
      headers: headers(),
      body: JSON.stringify(body)
    });

    if (res.ok) {
      showToast("Contraseña cambiada correctamente", "success");
    } else {
      showToast("Error al cambiar contraseña", "error");
    }

  } catch (e) {
    showToast("Error de conexión", "error");
  }
}

// =======================
// RECUPERAR PASSWORD (VALIDADO)
// =======================
async function recuperarPassword() {

  const usuario = JSON.parse(localStorage.getItem("usuario"));

  if (!usuario || !usuario.email) {
    showToast("No hay usuario logeado", "error");
    return;
  }

  const email = usuario.email;

  if (!validarEmail(email)) {
    showToast("Email inválido en sesión", "error");
    return;
  }

  try {
    const res = await fetch("/api/usuaris/forgot-password", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({ email })
    });

    if (res.ok) {
      showToast("Correo de recuperación enviado", "success");
    } else {
      showToast("Error enviando correo", "error");
    }

  } catch (e) {
    showToast("Error de conexión", "error");
  }
}

// =======================
// TOAST
// =======================
function showToast(message, type = "success") {
  const container = document.getElementById("toast-container");

  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.innerText = message;

  container.appendChild(toast);

  setTimeout(() => toast.remove(), 3000);
}