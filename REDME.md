# Assignment 3 - Digital Signage Management System

## Panoramica del Progetto
Questo progetto implementa un sistema software per la gestione di reti di **Digital Signage** (cartellonistica digitale). L'applicazione è progettata per gestire impianti pubblicitari (Led Wall), programmare i palinsesti e monitorare le performance delle campagne pubblicitarie attraverso un sistema di reporting basato su metriche di visualizzazione e dati demografici.

L'architettura segue il pattern **MVC (Model-View-Controller)** ed è divisa in un backend amministrativo e una simulazione client dei dispositivi fisici.

## Stack Tecnologico

* **Backend Framework:** Spring Boot 3.2.5
* **Linguaggio:** Java 17
* **Build Tool:** Maven
* **Database:** MySQL (con Spring Data JPA/Hibernate)
* **Frontend (Admin):** Thymeleaf, HTML5, CSS3, jQuery
* **Frontend (Client/Player):** HTML statico, JavaScript (Vanilla), XML
* **Sicurezza:** Spring Security (BCrypt, Authentication Provider)

## Architettura e Moduli

### 1. Gestione Impianti (Backend)
Il core dell'applicazione permette agli operatori di gestire il parco impianti.
* **Controller:** `ImpiantoController` gestisce le operazioni CRUD.
* **Entities:**
    * `Impianto`: Rappresenta il dispositivo fisico con coordinate geografiche (Lat/Lon) e stato di attivazione.
    * `Palinsesto`: Definisce la sequenza di riproduzione associata a un file XML fisico.

### 2. Player Multimediale (Client Simulation)
Il sistema simula il comportamento dei pannelli LED fisici attraverso pagine web dedicate (es. `index1.html`):
* **Parsing XML:** Il client legge file XML (es. `palinsesto1.xml`) per determinare la sequenza e la durata degli spot.
* **Rendering:** Utilizza un `iframe` per mostrare contenuti ricchi (HTML/CSS con animazioni).
* **Integrazione API Esterne:** Visualizza dati meteo in tempo reale tramite OpenWeatherMap API.
* **Beaconing:** Invia segnali di "heartbeat" al server ogni 2 minuti per monitorare l'attività e calcolare le impressions.

### 3. Reporting e Analytics
Il modulo `ReportController` calcola l'efficacia delle pubblicità.
* **Logica DEC (Daily Effective Circulation):** Implementa un algoritmo per stimare le *Impressions* basandosi su:
    * Tempo di visualizzazione effettivo (derivato dalle segnalazioni).
    * Popolazione locale (costante demografica Palermo).
    * Coefficienti di mobilità urbana.

## Sicurezza
L'accesso alle funzionalità amministrative è protetto da **Spring Security**:
* Login form-based con hashing delle password.
* L'endpoint `/ledwall` è pubblico per consentire ai dispositivi fisici di operare senza autenticazione manuale.
* Configurazione CORS per permettere le chiamate AJAX dai client simulati.

## Istruzioni per l'Installazione

### Prerequisiti
* Java JDK 17
* MySQL Server (Schema: `monitoraggio_impianti`)

### Avvio
1.  Clonare il repository.
2.  Configurare le credenziali del database nel file `src/main/resources/application.properties`.
3.  Eseguire il build e l'avvio tramite Maven Wrapper:

```bash
./mvnw spring-boot:run