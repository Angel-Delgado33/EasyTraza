const routes = {
    home: "/pages/home.html",
    materiaprima: "/pages/materiaprima.html",
    proveidor: "/pages/proveidor.html"
};

/* =========================
   PROTECCIÓN DE RUTAS
========================= */
function requireAuth() {
    const token = localStorage.getItem("token");

    if (!token) {
        window.location.href = "/login.html";
    }
}

/* =========================
   NAVEGACIÓN SPA
========================= */
async function navigate(page) {

    requireAuth();

    if (!routes[page]) return;

    window.currentPage = page;

    const res = await fetch(routes[page]);
    const html = await res.text();

    document.getElementById("app").innerHTML = html;

    requestAnimationFrame(() => {
        initSidebar();
        setActivePage();
    });
}

/* =========================
   INIT GLOBAL
========================= */
document.addEventListener("DOMContentLoaded", () => {
    requireAuth();

    // página inicial
    if (!window.currentPage) {
        navigate("home");
    }
});
