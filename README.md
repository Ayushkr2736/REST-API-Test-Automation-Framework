# Professional REST API Automation Framework

## 1. Project Overview
This repository contains a clean, scalable, and professional REST API automation framework built using Java and RestAssured. It is designed to be easily extensible and suitable for production-level API testing.

## 2. Tech Stack
* **Language**: Java 17
* **Testing Library**: RestAssured
* **Test Runner**: TestNG
* **Build Management**: Maven
* **Reporting**: ExtentReports v5
* **Logging**: Log4j2
* **Assertions**: AssertJ
* **Data Generation**: Java Faker
* **Configuration**: Owner API

## 3. Framework Architecture
The framework follows a clean architecture pattern:
* **Core Layer**: Reusable API clients, base classes, and core utilities.
* **Test Layer**: Environment-specific tests, endpoint definitions, and test runners.
* **Resource Layer**: Test data (JSON/XML), Response schemas, and Configuration properties.

## 4. Project Structure
```
src
├── main
│   └── java
│       ├── config        # Configuration interfaces (Owner API)
│       ├── core
│       │   ├── base      # BaseTest classes
│       │   ├── client    # APIClient utility (Request wrapper)
│       │   └── utilities # Logging filters and data utilities
│       └── models        # POJOs for Request/Response
│
└── test
    └── java
        ├── tests         # API Test cases (TestNG)
        ├── endpoints     # Endpoint path constants
        └── runners       # TestNG XML runners

resources
├── testdata             # JSON files for data-driven testing
├── schemas              # JSON schemas for validation
└── config               # Environment settings (config.properties)
```

## 5. Features
* **RestAssured Wrapper**: Standardized API methods with automatic logging.
* **Logging**: Integrated Log4j2 capturing Request URL, Body, and Response details.
* **Reporting**: Detailed ExtentReports including step-by-step API interactions.
* **Validation**: Support for JSON/XML response and Schema validation.
* **Authentication**: Built-in support for Basic and Bearer auth.
* **Data Driven**: Easy integration for JSON-based testing.

## 6. Running the Tests
To run the tests, ensure you have Java 17 and Maven installed.

```bash
mvn clean test
```
The TestNG configuration can be customized in `src/test/java/com/automation/runners/reqres-test.xml`.

## 7. Example API Endpoints
The framework includes example tests for [ReqRes API](https://reqres.in/):
* `GET /api/users`: List users and validate status 200.
* `POST /api/users`: Create user and validate JSON schema.
* `PUT /api/users/2`: Update user details.
* `DELETE /api/users/2`: Remove user.

## 8. Mock Server Setup
You can run a local mock API using `json-server`.

**Install JSON Server:**
```bash
npm install -g json-server
```

**Run Mock Server:**
```bash
json-server --watch db.json
```
Update `config.properties` to point `baseURL` to `http://localhost:3000`.

## 9. Future Improvements
* **Docker Support**: Containerized test execution.
* **CI/CD**: GitHub Actions pipeline for automated builds.
* **Contract Testing**: Integration with Pact or Spring Cloud Contract.
* **Postman Integration**: Exporting collections to RestAssured tests.

---
**Report Location**: `reports/ExtentReport.html`
