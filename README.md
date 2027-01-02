# AutoLoc

REST API for a car rental agency, built with Spring Boot as a case study on JPA modelling, JPQL and aspect-oriented programming (ESPRIT, 2026).

## Features

- Agencies, vehicles, equipment, clients, employees, reservations, contracts, payments and maintenance
- Assigning employees to agencies and equipment to vehicles
- Vehicle search by brand, price, status and agency with Spring Data derived queries
- JPQL reports: vehicles per agency, reservations per client
- Client endpoints based on DTOs mapped with MapStruct
- Logging, execution time and exception handling as AOP aspects, outside the business code

## Architecture

```mermaid
flowchart LR
  C[REST controllers] --> S[Services]
  S --> R[Spring Data repositories]
  R --> D[(MySQL)]
  A[Logging, performance and exception aspects] -.-> S
```

## Stack

Java 17, Spring Boot 4, Spring Data JPA, MapStruct, Lombok, AspectJ, MySQL, Maven.

## Run

Requires JDK 17 and a MySQL server on port 3307 with a `root` user and no password (local development defaults, see `src/main/resources/application.properties`). The `autoloc` database is created at startup.

```powershell
.\mvnw.cmd spring-boot:run
```

The API listens on http://localhost:8080. To use another database, set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`.

## Main endpoints

| Method | Path | Purpose |
|---|---|---|
| POST | `/agence/ajouterAgenceEtVehicules` | Create an agency with its vehicles |
| GET | `/agence/count-vehicules` | Vehicles per agency |
| GET | `/client/count-reservations` | Reservations per client |
| PUT | `/employe/affecter/{idEmploye}/{idAgence}` | Assign an employee to an agency |
| PUT | `/vehicule/affecterEquipement/{idVehicule}/{idEquipement}` | Add equipment to a vehicle |
| GET | `/vehicule/marque/{marque}/statut/{statut}` | Search by brand and status |
| GET | `/reservation/client/{idClient}` | Reservations of a client |

## Tests

```powershell
.\mvnw.cmd test
```

There is currently one test, which checks that the application context starts. It needs the MySQL server above.

## Limits and next steps

- Add unit and integration tests for the services and queries
- Extend DTOs to the other resources (only clients use them today)
- Add authentication

## License

[MIT](LICENSE)
