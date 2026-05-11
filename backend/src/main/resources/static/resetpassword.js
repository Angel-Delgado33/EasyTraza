const API = "/api/usuaris";

/* =========================
   TOKEN
========================= */
function getToken() {
  return new URLSearchParams(window.location.search).get("token");
}

/* =========================
   TOAST
========================= */
function showToast(message, type = "success") {
  const container = document.getElementById("toast-container");

  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.innerText = message;

  container.appendChild(toast);

  setTimeout(() => toast.remove(), 3000);
}


/* =========================
   RESET PASSWORD
========================= */
async function resetPassword() {

  const token = getToken();
  const newPassword = document.getElementById("newPassword").value;
  const confirmPassword = document.getElementById("confirmPassword").value;

  if (!token) {
    showToast("Token inválido o caducado", "error");
    return;
  }

  if (!newPassword || !confirmPassword) {
    showToast("Rellena todos los campos", "error");
    return;
  }

  if (newPassword !== confirmPassword) {
    showToast("Las contraseñas no coinciden", "error");
    return;
  }


  try {
    const res = await fetch(API + "/reset-password", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        token,
        newPassword
      })
    });

    if (!res.ok) {
      const msg = await res.text();
      showToast(msg || "Error al cambiar contraseña", "error");
      return;
    }

    showToast("Contraseña cambiada correctamente", "success");

    setTimeout(() => {
      window.location.href = "/login.html";
    }, 1500);

  } catch (e) {
    showToast("Error de conexión con el servidor", "error");
  }
}