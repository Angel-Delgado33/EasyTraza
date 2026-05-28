window.addEventListener("DOMContentLoaded", () => {

    const ctx = document.getElementById("salesChart");

    let currentMonth = new Date().getMonth() + 1;
    let currentYear = new Date().getFullYear();

    const months = [
        "Gener", "Febrer", "Març", "Abril",
        "Maig", "Juny", "Juliol", "Agost",
        "Setembre", "Octubre", "Novembre", "Desembre"
    ];

    // =========================
    // TOKEN + HEADERS
    // =========================
    function getToken() {
        return localStorage.getItem("token");
    }

    function headers() {
        return {
            "Authorization": "Bearer " + getToken(),
            "Content-Type": "application/json"
        };
    }

    // =========================
    // CHART
    // =========================
    const chart = new Chart(ctx, {
        type: "line",
        data: {
            labels: [],
            datasets: [{
                    label: "Productes venuts",
                    data: [],
                    tension: 0.3
                }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });

    // =========================
    // UPDATE CHART (con escala dinámica)
    // =========================
    function updateChart(data) {

        // días del mes actual
        const totalDias = new Date(currentYear, currentMonth, 0).getDate();

        // array completo
        const labels = [];
        const values = [];

        for (let dia = 1; dia <= totalDias; dia++) {

            labels.push(dia);

            // buscar si existe dato para ese día
            const found = data.find(d => d.dia === dia);

            values.push(found ? found.quantitat : 0);
        }

        const max = Math.max(...values, 0);

        chart.data.labels = labels;
        chart.data.datasets[0].data = values;

        chart.options.scales = {
            y: {
                beginAtZero: true,
                suggestedMax: max + 5
            }
        };

        chart.update();
    }
    // =========================
    // TITLE
    // =========================
    function updateTitle() {
        document.getElementById("monthTitle").textContent =
                `${months[currentMonth - 1]} ${currentYear}`;
    }

    // =========================
    // LOAD DATA FROM BACKEND
    // =========================
    async function loadChart() {

        try {
            const res = await fetch(
                    `/api/stats/productes-mensuals?year=${currentYear}&month=${currentMonth}`,
                    {
                        headers: headers()
                    }
            );

            if (!res.ok) {
                throw new Error("Error al carregar dades");
            }

            const data = await res.json();

            //console.log("DATA:", data);

            updateChart(data);

        } catch (err) {
            // console.error(err);
            updateChart([]);
        }
    }

    // =========================
    // EVENTS
    // =========================
    document.getElementById("prevMonth").onclick = () => {

        currentMonth--;

        if (currentMonth < 1) {
            currentMonth = 12;
            currentYear--;
        }

        updateTitle();
        loadChart();
    };

    document.getElementById("nextMonth").onclick = () => {

        currentMonth++;

        if (currentMonth > 12) {
            currentMonth = 1;
            currentYear++;
        }

        updateTitle();
        loadChart();
    };

    // =========================
    // INIT
    // =========================
    updateTitle();
    loadChart();
});