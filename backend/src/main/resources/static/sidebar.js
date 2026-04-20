function initSidebar() {
    const sidebar = document.querySelector(".sidebar");
    if (!sidebar) return;

    const buttons = sidebar.querySelectorAll("button");

    buttons.forEach(btn => {

        const route = btn.dataset.route;
        const action = btn.dataset.action;

        if (route) {
            btn.addEventListener("click", () => {
                window.location.href = `/${route}.html`;
            });
        }

        if (action === "logout") {
            btn.addEventListener("click", () => {
                localStorage.removeItem("token");
                localStorage.removeItem("usuario");
                window.location.href = "/login.html";
            });
        }
    });

    setActivePage();
}

/* =========================
   ACTIVE PAGE
========================= */
function setActivePage() {

    const path = window.location.pathname.toLowerCase();
    const buttons = document.querySelectorAll(".sidebar button");

    buttons.forEach(btn => btn.classList.remove("active"));

    if (path.includes("home")) buttons[0]?.classList.add("active");
    if (path.includes("materiaprima")) buttons[1]?.classList.add("active");
    if (path.includes("productofinal")) buttons[2]?.classList.add("active");
    if (path.includes("proveidor")) buttons[3]?.classList.add("active");
}