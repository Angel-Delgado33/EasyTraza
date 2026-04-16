function requireAuth() {
    const token = localStorage.getItem("token");

    if (!token) {
        window.location.href = "/login.html";
        return false;
    }

    return true;
}
async function authFetch(url, options = {}) {
    const token = localStorage.getItem("token");

    const res = await fetch(url, {
        ...options,
        headers: {
            ...(options.headers || {}),
            "Authorization": "Bearer " + token
        }
    });

    if (res.status === 401 || res.status === 403) {
        localStorage.removeItem("token");
        window.location.href = "/login.html";
        return;
    }

    return res;
}