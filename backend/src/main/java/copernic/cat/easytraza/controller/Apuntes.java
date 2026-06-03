/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

/**
 *
 * @author angel
 */
public class Apuntes {
    /*
   ------------------------------------------ 
   ---------Mostrar lotes por estado-----
   ------------------------------------------- 
    public interface LotRepository extends JpaRepository<Lot, Long> {

    List<Lot> findByEstat(EstatLot estat);
    }
    --------------------------------------------
    @Service
public class LotService {

    private final LotRepository lotRepository;

    public LotService(LotRepository lotRepository) {
        this.lotRepository = lotRepository;
    }

    public List<Lot> getLotsByEstat(EstatLot estat) {
        return lotRepository.findByEstat(estat);
    }
}
    -------------------------------------------------------
    @RestController
@RequestMapping("/api/lots")
public class LotController {

    private final LotService lotService;

    public LotController(LotService lotService) {
        this.lotService = lotService;
    }

    @GetMapping("/estat/{estat}")
    public List<Lot> getByEstat(@PathVariable EstatLot estat) {
        return lotService.getLotsByEstat(estat);
    }
}
    -------------------------------------------------------
    <!DOCTYPE html>
<html>
<head>
    <title>Lots per estat</title>
</head>
<body>

<h2>Filtrar lots per estat</h2>

<!-- Botones por estado -->
<button onclick="carregarLots('DISPONIBLE')">Disponibles</button>
<button onclick="carregarLots('CONSUMIT')">Consumits</button>
<button onclick="carregarLots('CADUCAT')">Caducats</button>

<hr>

<h3>Resultat</h3>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Codi lot</th>
            <th>Estat</th>
        </tr>
    </thead>

    <tbody id="taula-lots">
    </tbody>
</table>

<script src="app.js"></script>

</body>
</html>
    -----------------------------------------------------------
    async function carregarLots(estat) {

    try {
        const response = await fetch(`/api/lots/estat/${estat}`);
        const data = await response.json();

        const tbody = document.getElementById("taula-lots");
        tbody.innerHTML = "";

        data.forEach(lot => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${lot.loteId}</td>
                <td>${lot.loteCodigo}</td>
                <td>${lot.estat}</td>
            `;

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error("Error carregant lots:", error);
    }
}
    --------------------------------------------------
    Contador por estado de lote
    --------------------------------------------------
    public interface LotRepository extends JpaRepository<Lot, Long> {

    @Query("""
        SELECT l.estat, COUNT(l)
        FROM Lot l
        GROUP BY l.estat
    """)
    List<Object[]> comptarPerEstat();
}
    -----------------------------------------------------------
    @Service
public class LotService {

    private final LotRepository repo;

    public LotService(LotRepository repo) {
        this.repo = repo;
    }

    public List<Object[]> getContadors() {
        return repo.comptarPerEstat();
    }
}
    ---------------------------------------------------------------------
    @RestController
@RequestMapping("/api/lots")
public class LotController {

    private final LotService service;

    public LotController(LotService service) {
        this.service = service;
    }

    @GetMapping("/contadors")
    public List<Object[]> contadors() {
        return service.getContadors();
    }
}
    ----------------------------------------------------------------------
    <!DOCTYPE html>
<html>
<head>
    <title>Contadors lots</title>
</head>
<body>

<h2>Contadors per estat</h2>

<ul id="contadors"></ul>

<script src="app.js"></script>

</body>
</html>
    -----------------------------------------------------------------------------
    async function carregarContadors() {

    const res = await fetch("/api/lots/contadors");
    const data = await res.json();

    const ul = document.getElementById("contadors");
    ul.innerHTML = "";

    data.forEach(item => {

        const estat = item[0];
        const total = item[1];

        const li = document.createElement("li");
        li.textContent = `${estat}: ${total}`;

        ul.appendChild(li);
    });
}

window.onload = carregarContadors;
    ------------------------------------------
    Contador de albaranes cliente por estado
    -------------------------------------------
    public interface AlbaraClientRepository extends JpaRepository<AlbaraClient, Long> {

    @Query("""
        SELECT a.estat, COUNT(a)
        FROM AlbaraClient a
        GROUP BY a.estat
    """)
    List<Object[]> comptarPerEstat();
}
    -----------------------------------------------------------------------------
    @Service
public class AlbaraClientService {

    private final AlbaraClientRepository repo;

    public AlbaraClientService(AlbaraClientRepository repo) {
        this.repo = repo;
    }

    public List<Object[]> getContadors() {
        return repo.comptarPerEstat();
    }
}
    -------------------------------------------------------------------------------
    @RestController
@RequestMapping("/api/albaraclient")
public class AlbaraClientController {

    private final AlbaraClientService service;

    public AlbaraClientController(AlbaraClientService service) {
        this.service = service;
    }

    @GetMapping("/contadors")
    public List<Object[]> contadors() {
        return service.getContadors();
    }
}
    -----------------------------------------------------------------------------
    <!DOCTYPE html>
<html>
<head>
    <title>Contadores Albaranes Cliente</title>
</head>
<body>

<h2>Contadores por estado</h2>

<ul id="contadors"></ul>

<script src="app.js"></script>

</body>
</html>
    ----------------------------------------------------------------------------
    async function carregarContadors() {

    const res = await fetch("/api/albaraclient/contadors");
    const data = await res.json();

    const ul = document.getElementById("contadors");
    ul.innerHTML = "";

    data.forEach(item => {

        const estat = item[0];
        const total = item[1];

        const li = document.createElement("li");
        li.textContent = `${estat}: ${total}`;

        ul.appendChild(li);
    });
}

window.onload = carregarContadors;
    ----------------------------------------------------
    Filtrar por estado albaraclient
    ----------------------------------------------------
    public interface AlbaraClientRepository extends JpaRepository<AlbaraClient, Long> {

    List<AlbaraClient> findByEstat(EstatAlbaraClient estat);
}
    -----------------------------------------------------------------
    @Service
public class AlbaraClientService {

    private final AlbaraClientRepository repo;

    public AlbaraClientService(AlbaraClientRepository repo) {
        this.repo = repo;
    }

    public List<AlbaraClient> getByEstat(EstatAlbaraClient estat) {
        return repo.findByEstat(estat);
    }
}
    ----------------------------------------------------------------------
    @RestController
@RequestMapping("/api/albaraclient")
public class AlbaraClientController {

    private final AlbaraClientService service;

    public AlbaraClientController(AlbaraClientService service) {
        this.service = service;
    }

    @GetMapping("/estat/{estat}")
    public List<AlbaraClient> getByEstat(@PathVariable EstatAlbaraClient estat) {
        return service.getByEstat(estat);
    }
}
    <!DOCTYPE html>
<html>
<head>
    <title>Albaranes Cliente</title>
</head>
<body>

<h2>Filtrar albaranes por estado</h2>

<button onclick="carregar('PENDENT')">Pendent</button>
<button onclick="carregar('LLIURAT')">Lliurat</button>

<hr>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Data</th>
            <th>Estat</th>
            <th>Client</th>
        </tr>
    </thead>

    <tbody id="taula"></tbody>
</table>

<script src="app.js"></script>

</body>
</html>
    -------------------------------------------------------------------------
    async function carregar(estat) {

    const res = await fetch(`/api/albaraclient/estat/${estat}`);
    const data = await res.json();

    const tbody = document.getElementById("taula");
    tbody.innerHTML = "";

    data.forEach(a => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${a.id}</td>
            <td>${a.dataHora}</td>
            <td>${a.estat}</td>
            <td>${a.client?.id}</td>
        `;

        tbody.appendChild(row);
    });
}
    ------------------------------------
    AlbaraClient filtrar por client + estat
    ----------------------------------------
    public interface AlbaraClientRepository extends JpaRepository<AlbaraClient, Long> {

    List<AlbaraClient> findByEstatAndClientId(
        EstatAlbaraClient estat,
        Long clientId
    );
}
    ---------------------------------------------------------------
    @Service
public class AlbaraClientService {

    private final AlbaraClientRepository repo;

    public AlbaraClientService(AlbaraClientRepository repo) {
        this.repo = repo;
    }

    public List<AlbaraClient> getByEstatAndClient(
        EstatAlbaraClient estat,
        Long clientId
    ) {
        return repo.findByEstatAndClientId(estat, clientId);
    }
}
    -----------------------------------------------------------
    @RestController
@RequestMapping("/api/albaraclient")
public class AlbaraClientController {

    private final AlbaraClientService service;

    public AlbaraClientController(AlbaraClientService service) {
        this.service = service;
    }

    @GetMapping("/filtrar")
    public List<AlbaraClient> filtrar(
        @RequestParam EstatAlbaraClient estat,
        @RequestParam Long clientId
    ) {
        return service.getByEstatAndClient(estat, clientId);
    }
}
    -------------------------------------------------------------------
    <!DOCTYPE html>
<html>
<head>
    <title>Filtre doble</title>
</head>
<body>

<h2>Filtrar albaranes</h2>

<select id="estat">
    <option value="PENDENT">Pendent</option>
    <option value="LLIURAT">Lliurat</option>
</select>

<input type="number" id="clientId" placeholder="ID client">

<button onclick="filtrar()">Buscar</button>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Data</th>
            <th>Estat</th>
            <th>Client</th>
        </tr>
    </thead>

    <tbody id="taula"></tbody>
</table>

<script src="app.js"></script>

</body>
</html>
    ---------------------------------------------
    async function filtrar() {

    const estat = document.getElementById("estat").value;
    const clientId = document.getElementById("clientId").value;

    const url = `/api/albaraclient/filtrar?estat=${estat}&clientId=${clientId}`;

    const res = await fetch(url);
    const data = await res.json();

    const tbody = document.getElementById("taula");
    tbody.innerHTML = "";

    data.forEach(a => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${a.id}</td>
            <td>${a.dataHora}</td>
            <td>${a.estat}</td>
            <td>${a.client?.id}</td>
        `;

        tbody.appendChild(row);
    });
}
    -----------------------------------------------------------------------
    Listar entre fechas albara client
    ---------------------------------------------
    public interface AlbaraClientRepository extends JpaRepository<AlbaraClient, Long> {

    List<AlbaraClient> findByDataHoraBetween(
        LocalDateTime ini,
        LocalDateTime fi
    );
}
    ---------------------------------------
    @Service
public class AlbaraClientService {

    private final AlbaraClientRepository repo;

    public AlbaraClientService(AlbaraClientRepository repo) {
        this.repo = repo;
    }

    public List<AlbaraClient> getBetweenDates(
        LocalDateTime ini,
        LocalDateTime fi
    ) {
        return repo.findByDataHoraBetween(ini, fi);
    }
}
    ------------------------------
    @RestController
@RequestMapping("/api/albaraclient")
public class AlbaraClientController {

    private final AlbaraClientService service;

    public AlbaraClientController(AlbaraClientService service) {
        this.service = service;
    }

    @GetMapping("/fechas")
    public List<AlbaraClient> getByDates(
        @RequestParam String ini,
        @RequestParam String fi
    ) {

        LocalDateTime start = LocalDateTime.parse(ini);
        LocalDateTime end = LocalDateTime.parse(fi);

        return service.getBetweenDates(start, end);
    }
}
    ---------------------------------------------------
    <!DOCTYPE html>
<html>
<head>
    <title>Filtrar por fechas</title>
</head>
<body>

<h2>Buscar albaranes por fecha</h2>

<label>Inicio:</label>
<input type="datetime-local" id="ini">

<label>Fin:</label>
<input type="datetime-local" id="fi">

<button onclick="buscar()">Buscar</button>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Fecha</th>
            <th>Estado</th>
        </tr>
    </thead>

    <tbody id="taula"></tbody>
</table>

<script src="app.js"></script>

</body>
</html>
    ---------------------------------------
    async function buscar() {

    const ini = document.getElementById("ini").value;
    const fi = document.getElementById("fi").value;

    const url = `/api/albaraclient/fechas?ini=${ini}&fi=${fi}`;

    const res = await fetch(url);
    const data = await res.json();

    const tbody = document.getElementById("taula");
    tbody.innerHTML = "";

    data.forEach(a => {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${a.id}</td>
            <td>${a.dataHora}</td>
            <td>${a.estat}</td>
        `;

        tbody.appendChild(row);
    });
}
    */
}
