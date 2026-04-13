function goHome() {
  window.location.href = "/home.html";
}

function goMaterias() {
  window.location.href = "/materiaprima.html";
}

function goProveedores() {
  window.location.href = "/proveidor.html";
}

function logout() {
  localStorage.removeItem("usuario");
  window.location.href = "/login.html";
}

/* ===== MARCAR PÁGINA ACTIVA AUTOMÁTICAMENTE ===== */
document.addEventListener("DOMContentLoaded", () => {
    const path = window.location.pathname.toLowerCase();

    const buttons = document.querySelectorAll(".sidebar button");

    buttons.forEach(btn => btn.classList.remove("active"));

    if (path.includes("home")) {
        buttons[0]?.classList.add("active");
    }

    if (path.includes("materiaprima")) {
        buttons[1]?.classList.add("active");
    }

    if (path.includes("login")) {
        buttons.forEach(b => b.classList.remove("active"));
    }
});
function setActivePage() {
    const path = window.location.pathname.toLowerCase();

    const buttons = document.querySelectorAll(".sidebar button");

    if (!buttons.length) return;

    // quitar active siempre
    buttons.forEach(btn => btn.classList.remove("active"));

    // HOME
    if (path.includes("home")) {
        buttons[0]?.classList.add("active");
    }

    // MATERIAS PRIMAS
    if (path.includes("materiaprima")) {
        buttons[1]?.classList.add("active");
    }
    // PROVEIDORS
    if (path.includes("proveidor")) {
        buttons[2]?.classList.add("active");
    }
}