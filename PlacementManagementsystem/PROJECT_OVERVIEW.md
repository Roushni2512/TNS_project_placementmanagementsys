# Placement Management System — Project Briefing

## 1. What this project is

A Spring Boot REST API for a **Placement Management System**, built with five modules that each follow the same four-layer architecture: **Entity → Repository → Service → Controller**.

| Module | Purpose |
|---|---|
| Product | Teaching/reference module — the original example the rest of the app was modeled on |
| Admin | Admin user accounts |
| User | Application users (e.g. students) |
| Placement | Records of a student being placed at a company |
| Certificate | Certificates issued to students |

## 2. Tech stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.1.0 |
| Data access | Spring Data JPA (Hibernate) |
| Database | PostgreSQL (`placementmanagementsystem`) |
| Build tool | Maven (via `mvnw` wrapper) |
| API style | REST, JSON over HTTP |
| Testing tool | Postman |

## 3. Architecture pattern

Every module follows the same 4-layer flow, with no extra layers (no DTOs, no Lombok, no security, no service interfaces):

```
Client (Postman)
      │
      ▼
Controller   (@RestController — receives HTTP request, calls the service)
      │
      ▼
Service      (@Service — holds business logic, calls the repository)
      │
      ▼
Repository   (interface extends JpaRepository — talks to the database)
      │
      ▼
Entity       (@Entity — maps a Java class to a database table)
      │
      ▼
PostgreSQL
```

**Naming convention used throughout:**
- Repository field in the Service is abbreviated to the entity's initials + `r` (e.g. `pr`, `ar`, `ur`, `cr`)
- Service field in the Controller is abbreviated to the entity's initials + `s` (e.g. `ps`, `as`, `us`, `cs`)
- Method names follow the pattern: `registerX()` (save), `listXEntityData()` (get all), `deleteX()` (delete)

## 4. Package structure

```
src/main/java/com/example/PlacementManagementsystem/
├── entity/
│   ├── ProductEntity.java
│   ├── AdminEntity.java
│   ├── UserEntity.java
│   ├── PlacementEntity.java
│   └── CertificateEntity.java
├── repository/
│   ├── ProductRepository.java
│   ├── AdminRepository.java
│   ├── UserRepository.java
│   ├── PlacementRepository.java
│   └── CertificateRepository.java
├── service/
│   ├── ProductService.java
│   ├── AdminService.java
│   ├── UserService.java
│   ├── PlacementService.java
│   └── CertificateService.java
└── controller/
    ├── ProductController.java
    ├── AdminController.java
    ├── UserController.java
    ├── PlacementController.java
    └── CertificateController.java
```

## 5. Entity annotations used (same on every entity)

```java
@Entity
@Table(name = "table_name")
public class SomeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // fields, no-arg constructor, all-args constructor, getters, setters
}
```

- `@Entity` — marks the class as a JPA-managed table
- `@Table(name = "...")` — sets the actual database table name
- `@Id` — marks the primary key field
- `@GeneratedValue(strategy = GenerationType.IDENTITY)` — auto-increments the id, delegated to PostgreSQL

## 6. Modules, fields, and endpoints

### 6.1 Product (reference/teaching module)
**Table:** `product_entity`
**Fields:** `id (Integer)`, `name (String)`, `email (String)`

| Method | Endpoint | Body |
|---|---|---|
| POST | `/saveProduct` | `{"name":"...","email":"..."}` |
| GET | `/getAllProducts` | — |
| DELETE | `/deleteProduct/{id}` | — |

### 6.2 Admin
**Table:** `admin_entity`
**Fields:** `id (Integer)`, `name (String)`, `email (String)`, `username (String)`, `password (String)`

| Method | Endpoint | Body |
|---|---|---|
| POST | `/saveAdmin` | `{"name":"Test Admin","email":"admin@test.com","username":"admin1","password":"pass123"}` |
| GET | `/getAllAdmins` | — |
| DELETE | `/deleteAdmin/{id}` | — |

### 6.3 User
**Table:** `user_entity`
**Fields:** `id (Integer)`, `name (String)`, `email (String)`, `username (String)`, `password (String)`

| Method | Endpoint | Body |
|---|---|---|
| POST | `/saveUser` | `{"name":"Test User","email":"user@test.com","username":"user1","password":"pass123"}` |
| GET | `/getAllUsers` | — |
| DELETE | `/deleteUser/{id}` | — |

### 6.4 Placement
**Table:** `placement_entity`
**Fields:** `id (Integer)`, `studentName (String)`, `companyName (String)`, `packageOffered (String)`, `placementDate (String)`

> Note: the field is named `packageOffered`, not `package`, because `package` is a reserved keyword in Java.

| Method | Endpoint | Body |
|---|---|---|
| POST | `/savePlacement` | `{"studentName":"Test Student","companyName":"Acme Corp","packageOffered":"6 LPA","placementDate":"2026-08-20"}` |
| GET | `/getAllPlacements` | — |
| DELETE | `/deletePlacement/{id}` | — |

### 6.5 Certificate
**Table:** `certificate_entity`
**Fields:** `id (Integer)`, `studentName (String)`, `courseName (String)`, `issueDate (String)`

| Method | Endpoint | Body |
|---|---|---|
| POST | `/saveCertificate` | `{"studentName":"Test Student","courseName":"Full Stack Development","issueDate":"2026-08-20"}` |
| GET | `/getAllCertificates` | — |
| DELETE | `/deleteCertificate/{id}` | — |

## 7. Database configuration

- **Database engine:** PostgreSQL 18
- **Database name:** `placementmanagementsystem`
- **Connection:** `jdbc:postgresql://localhost:5432/placementmanagementsystem`
- **Table creation:** `spring.jpa.hibernate.ddl-auto=update` — Hibernate creates/updates tables automatically from the entity classes on startup, no manual SQL needed
- **5 tables** exist, one per entity: `product_entity`, `admin_entity`, `user_entity`, `placement_entity`, `certificate_entity`

## 8. How to run the project

```bash
# from the project root
.\mvnw.cmd spring-boot:run
```

The application starts on **http://localhost:8080**. Confirm it's up by checking the console for:
```
Started PlacementManagementsystemApplication in X seconds
```

## 9. How to test with Postman

For every module:
1. **Create** — `POST` to the module's save endpoint, Body → raw → JSON, paste the sample body from section 6, Send. Response returns the saved row with a generated `id`.
2. **List all** — `GET` to the module's get-all endpoint. Returns a JSON array of all rows.
3. **Delete** — `DELETE` to the module's delete endpoint with the `id` from step 1 in the URL path. Returns 200 with no body.

All 15 endpoints (5 modules × 3 operations) have been manually tested end-to-end and confirmed working.

## 10. Known limitations (good to mention proactively in a presentation)

- **Only Create / Get-all / Delete** are implemented — no Get-by-ID and no Update, for any module (including Product). This mirrors the original teaching example, which didn't demonstrate those either.
- **Fields for Admin, User, Placement, and Certificate are reasonable placeholders**, not sourced from a formal requirements document — no assignment spec was available, so common-sense fields were used and can be renamed easily since every module follows an identical pattern.
- **No security** — no authentication, no authorization, no password hashing (passwords are stored in plain text). Deliberate, to match the simple teaching style of the existing code; would need to change before any real deployment.
- **No validation** — a request with missing/blank fields will still save (empty strings/nulls allowed).
- **No DTOs** — entities are returned directly as JSON responses, which is fine for a teaching project but not typical of production-grade APIs.

## 11. Possible next steps (if asked "what would you add next?")

- Get-by-ID and Update endpoints for full CRUD on every module
- Basic field validation (`@NotNull`, `@Email`, etc.)
- Password hashing for Admin/User
- Foreign-key relationships (e.g. linking Placement/Certificate records to a specific User)
- Spring Security for login/auth
