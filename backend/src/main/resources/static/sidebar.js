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

    const path = window.location.pathname
        .toLowerCase()
        .split("/")
        .pop()
        .replace(".html", "");

    const buttons = document.querySelectorAll(".sidebar button");

    buttons.forEach(btn => {
        btn.classList.remove("active");

        const route = btn.dataset.route;

        if (route && route === path) {
            btn.classList.add("active");
        }
    });
}