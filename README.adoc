= EasyTraza - Projecte 4
:toc:

== 📌 Descripció del projecte

EasyTraza és una aplicació de gestió i traçabilitat industrial desenvolupada amb arquitectura client-servidor.

El sistema permet gestionar tot el flux de producció d’una empresa:
des de la recepció de matèries primeres fins al lliurament de productes finals als clients.

L’aplicació està formada per:
- Backend: Spring Boot (API REST)
- Client Mobile: Android (Kotlin + Jetpack Compose)
- Client Web

== 🎯 Objectiu

L’objectiu del projecte és garantir la traçabilitat completa dels productes, controlant:
- Lots de matèria primera
- Producció de productes finals
- Albarans de proveïdor i client
- Gestió d’usuaris i operaris

== ⚙️ Funcionalitats principals

=== Gestió d’usuaris
- Login i autenticació
- Gestió de rols (ADMIN i TREBALLADOR)
- Edició de perfil

=== Gestió de proveïdors i clients
- CRUD de proveïdors
- CRUD de clients

=== Matèries primeres i productes
- CRUD de matèries primeres
- CRUD de productes finals

=== Lots de producció
- Creació de lots
- Inici de lot (estat: obert)
- Finalització de lot (estat: acabat)
- Traçabilitat per matèria primera

=== Albarans de proveïdor
- Recepció de lots
- Associació a proveïdor i data
- Emmagatzematge de lots rebuts

=== Albarans de client
- Creació d’albarans amb línies de producció
- Associació a client
- Estat pendent / lliurat
- Restricció de modificació quan està lliurat

=== Producció
- Creació de línies de producció
- Associació de productes, operaris i lots
- Control de quantitats produïdes

=== Estadístiques
- Gràfic mensual de vendes
- Filtrat per producte o tots els productes
- Visualització per dies del mes

== 📱 Tecnologies utilitzades

- Spring Boot (Backend REST)
- Spring Security
- JPA / Hibernate
- MySQL
- Kotlin + Jetpack Compose (Android)
- HTML + Thymeleaf (Web)
- Git + GitLab

== 🎥 Vídeo del projecte

👉 Enllaç al vídeo:
https://drive.google.com/file/d/1KODLqar3lgGNF40DIDPay5Es9GrcznF1/view?usp=sharing

== 👨‍💻 Autor
Ángel Delgado