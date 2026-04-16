const routes = {
    home: "/pages/home.html",
    materiaprima: "/pages/materiaprima.html",
    proveidor: "/pages/proveidor.html"
};

async function navigate(page) {
    requireAuth();

    const res = await fetch(routes[page]);
    const html = await res.text();

    document.getElementById("app").innerHTML = html;

    initSidebar();
}
