# First Java CRUD – REST API Extension

A Spring Boot customer management application with a **REST API** and a **web GUI** that operate on the same data.

| | |
|---|---|
| **Student** | Murat Açıkgöz |
| **Student ID** | **79865** |
| **Course** | Team Project – IT, Vistula University |
| **Repository** | https://github.com/murat79865/First-Java-CRUD-REST |

## Technologies

Java 17 · Spring Boot 3.3 (Web, Data JPA, Validation) · H2 database (file) · springdoc-openapi (Swagger UI) · JUnit 5 + MockMvc

## Architecture

```
Browser GUI (static/index.html) ─┐
Postman / curl / Swagger UI ─────┴─► CustomerController ──► CustomerService ──► CustomerRepository ──► H2 database
                                     InfoController            (validation,          (Spring Data JPA)
                                     ApiExceptionHandler        business rules)
```

- **Controller** – HTTP layer: maps URLs and methods, returns JSON and status codes.
- **Service** – business logic (e.g. unique e-mail check), transactions.
- **Repository** – database access with Spring Data JPA.
- **ApiExceptionHandler** – turns errors into consistent JSON responses (400 / 404).

## Running the application

Requirements: **Java 17+** and **Maven 3.9+** (or IntelliJ IDEA).

```bash
mvn spring-boot:run
```

| URL | What it is |
|---|---|
| http://localhost:8080 | Web GUI (list, add, edit, delete, filter customers) |
| http://localhost:8080/api/customers | REST API |
| http://localhost:8080/swagger-ui.html | Swagger UI – interactive API documentation |
| http://localhost:8080/h2-console | H2 console (JDBC URL `jdbc:h2:file:./data/customers`, user `sa`, no password) |

Run the automated tests:

```bash
mvn test
```

Sample customers are created automatically on the first start. Data is stored in `./data/` and survives restarts.

## REST API endpoints

| Method | Endpoint | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 | |
| GET | `/api/customers?name=John` | Filter customers by first or last name (case-insensitive) | 200 | |
| GET | `/api/customers/{id}` | Return a customer by ID | 200 | 404 |
| POST | `/api/customers` | Create a customer | 201 + `Location` header | 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200 | 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 | 404 |
| GET | `/api/info` | Application information (public) | 200 | |
| GET | `/api/customers/statistics` | Total number of customers + contributor ID (partner contribution) | 200 | |

Validation rules: `firstName` and `lastName` are required (max 50 characters), `email` is required, must be a valid e-mail address and must be unique.

## Example API requests

All requests are also available in [`api-requests.http`](api-requests.http) (IntelliJ IDEA HTTP Client).

**Get all customers**

```bash
curl http://localhost:8080/api/customers
```
```json
[
  { "id": 1, "firstName": "John", "lastName": "Smith", "email": "john.smith@example.com" },
  { "id": 2, "firstName": "Anna", "lastName": "Kowalska", "email": "anna.kowalska@example.com" }
]
```

**Filter by name**

```bash
curl "http://localhost:8080/api/customers?name=John"
```

**Create a customer → 201 Created**

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Maria","lastName":"Wisniewska","email":"maria.w@example.com"}'
```
```json
{ "id": 5, "firstName": "Maria", "lastName": "Wisniewska", "email": "maria.w@example.com" }
```

**Update a customer → 200 OK**

```bash
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith-Brown","email":"john.smith@example.com"}'
```

**Delete a customer → 204 No Content**

```bash
curl -X DELETE http://localhost:8080/api/customers/4
```

**Customer not found → 404**

```bash
curl http://localhost:8080/api/customers/999
```
```json
{
  "timestamp": "2026-12-04T10:15:30Z",
  "status": 404,
  "error": "Not Found",
  "message": "Customer with id 999 not found",
  "path": "/api/customers/999"
}
```

**Invalid data → 400**

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"","lastName":"Test","email":"not-an-email"}'
```
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "fieldErrors": {
    "firstName": "firstName is required",
    "email": "email must be a valid e-mail address"
  }
}
```

**Application information**

```bash
curl http://localhost:8080/api/info
```
```json
{ "studentId": "79865", "applicationName": "First Java CRUD REST", "version": "1.1.0" }
```

**Statistics (partner contribution)**

```bash
curl http://localhost:8080/api/customers/statistics
```
```json
{ "totalCustomers": 4, "contributorStudentId": "PARTNER_STUDENT_ID" }
```

## Screenshots

All screenshots are in the [`doc`](doc) directory:

| File | Shows |
|---|---|
| `doc/01-app-running.png` | Application running locally (GUI) |
| `doc/02-get-all.png` | GET /api/customers |
| `doc/03-post.png` | POST – customer created (201) |
| `doc/04-put.png` | PUT – customer updated (200) |
| `doc/05-delete.png` | DELETE – customer deleted (204) |
| `doc/06-filter.png` | GET /api/customers?name=John |
| `doc/07-error-404.png` | Error response (404 Not Found) |
| `doc/08-statistics.png` | GET /api/customers/statistics |
| `doc/09-info.png` | GET /api/info |
| `doc/10-tests.png` | Automated tests passing |

## Team collaboration

| Contribution | Pull Request |
|---|---|
| My partner (student ID PARTNER_STUDENT_ID) implemented `GET /api/customers/statistics` in this repository | PR_LINK_IN_MY_REPO |
| I implemented the equivalent endpoint in my partner's repository | PR_LINK_IN_PARTNER_REPO |
