# Customer Products App

Jednoduchá aplikácia na zobrazenie produktov dostupných pre zákazníka a vypnutie aktívneho produktu.  
Riešenie bolo vytvorené ako technické zadanie pre O2.

## Prehľad riešenia

Aplikácia modeluje zoznam produktov zákazníka, pri ktorých je možné vidieť názov, cenu a aktuálny stav `ON` / `OFF`.

Používateľské rozhranie je implementované pomocou **Thymeleaf**. Aplikácia zároveň poskytuje samostatné **REST API**, ktoré simuluje rozhranie backend systému pre prácu s produktmi.

Dáta sú uložené iba v pamäti aplikácie pomocou in-memory repository. Nie je použitá externá databáza, preto sa po reštarte aplikácie obnoví pôvodný mock stav produktov.

## Funkcionalita

V súlade s požiadavkami zadania aplikácia pokrýva:
- **UC 1: Zobrazenie produktov zákazníka**
  - Zoznam dostupných produktov.
  - Informácie o názve, cene a stave (`ON` / `OFF`).
- **UC 2: Vypnutie produktu**
  - Možnosť vypnúť produkt v stave `ON`.
  - Automatická aktualizácia zoznamu po vypnutí.
  - Vypnutý produkt zostáva v zozname.

## Použité technológie

- **Java 21**
- **Spring Boot 4.1.0**
- **Maven**
- **Thymeleaf** (Server-side rendering)
- **Lombok**
- **JUnit 5 / Mockito**

## Architektúra

Aplikácia používa jednoduchú vrstvenú štruktúru:
`Controller → Service → Repository → In-memory data`

Riešenie obsahuje:
- **Thymeleaf controller** pre zobrazenie používateľského rozhrania,
- **REST controller** pre API operácie s produktmi,
- **Servisnú vrstvu** s biznis logikou,
- **In-memory repository** ako mock dátový zdroj.

## Spustenie aplikácie

### Požiadavky
- Java 21

Lokálna inštalácia Maven nie je potrebná, pretože projekt obsahuje Maven Wrapper.

### Kroky na spustenie
1. **Naklonujte repozitár:**
   ```bash
   git clone https://github.com/thisisrollie/o2-task.git
   ```
2. **Prejdite do priečinka projektu:**
   ```bash
   cd o2-task
   ```
3. **Voliteľne spustite testy:**

    Na Linuxe / macOS:
   ```bash
   ./mvnw clean test
   ```
    Na Windows:
    ```cmd
   mvnw.cmd clean test
   ```

4. **Spustite aplikáciu:**

    Na Linuxe / macOS:
   ```bash
   ./mvnw spring-boot:run
   ```
    Na Windows:
    ```cmd
   mvnw.cmd spring-boot:run
   ```

5. **Otvorte aplikáciu v prehliadači:**
   [http://localhost:8080/products](http://localhost:8080/products)

## REST API

Aplikácia poskytuje REST API, ktoré predstavuje simulované rozhranie backend systému.

### Získanie všetkých produktov
`GET /api/products`

Vráti zoznam všetkých produktov dostupných pre zákazníka vrátane ich aktuálneho stavu.

### Vypnutie produktu
`PATCH /api/products/{id}/disable`

Zmení stav produktu na `OFF`. Ak je produkt už v stave `OFF`, jeho stav sa nezmení.

## Zjednodušenia

V súlade so zadaním riešenie zámerne neobsahuje:
- databázu (použitý in-memory mock),
- prihlasovanie a autorizáciu,
- Docker a komplexný deployment,
- podporu viacerých zákazníkov.

## Čo by som doplnil alebo zlepšil pri väčšom rozsahu

Pri väčšom časovom priestore a produkčnejšom rozsahu riešenia by som sa zameral najmä na rozšírenie backendovej časti aplikácie:

- **Perzistencia dát:** nahradenie in-memory repository reálnou databázou, napríklad PostgreSQL, a doplnenie databázových migrácií pomocou Liquibase alebo Flyway.
- **JPA/Hibernate model:** vytvorenie plnohodnotného dátového modelu pre produkty, zákaznícke produktové nastavenia a históriu zmien stavov.
- **Spring Security:** pridanie autentifikácie a autorizácie, aby používateľ mohol pracovať iba s produktmi, ku ktorým má oprávnenie.
- **Role a oprávnenia:** oddelenie zákazníckych a administrátorských operácií, napríklad zákazník môže produkt vypnúť, zatiaľ čo administrátor môže spravovať katalóg produktov.
- **Validácia biznis pravidiel:** doplnenie kontrol, či produkt existuje, či je dostupný pre daného zákazníka a či je možné vykonať požadovanú zmenu stavu.
- **Jednotné spracovanie chýb:** zavedenie globálneho `@ControllerAdvice` pre konzistentné API odpovede pri chybách.
- **Pagination, sorting a filtering:** doplnenie stránkovania, triedenia a filtrovania produktov pri väčšom množstve dát.
- **Audit a logovanie:** evidencia histórie zmien stavu produktu a doplnenie technického logovania dôležitých operácií, prípadne pomocou Spring AOP pre opakujúce sa cross-cutting concerny.
- **Testovacia stratégia:** rozšírenie testov podľa jednotlivých vrstiev aplikácie – unit testy pre servisnú logiku a biznis pravidlá, controller testy pre REST API pomocou MockMvc a integračné testy s reálnym Spring kontextom a PostgreSQL databázou cez Testcontainers.
- **API dokumentácia:** doplnenie OpenAPI/Swagger dokumentácie pre jednoduchšie testovanie a čitateľnosť API.
- **Frontend rozšírenie:** v ďalšom kroku by bolo možné napojiť UI priamo na REST API pomocou JavaScriptu alebo Reactu.