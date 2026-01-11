# FakerAPI Automation Test

This project contains automated API tests for the [FakerAPI](https://fakerapi.it/en) service using **Java**, **RestAssured**, **JUnit 5**, and **Allure** for reporting.

---

## 🛠️ Prerequisites

- Intellij IDEA
- Java 11
- Maven 3.9+
- Internet connection to access the FakerAPI
- Optional: [Allure Commandline](https://docs.qameta.io/allure/#_get_started) for report generation (if not using Maven plugin)

---

## ⚙️ Project Structure

Automation_Api/
├─ src/main/java/client/
│ └─ CreditCardClient.java # API client for credit card endpoints
├─ src/test/java/tests/
│ └─ CreditCardApiTest.java # JUnit 5 test cases
├─ src/test/java/utils/
│ └─ BaseTest.java # Base class for setup (if any)
├─ pom.xml # Maven dependencies and plugins
└─ README.md


---

## 📦 Dependencies

Key dependencies included in `pom.xml`:

- **RestAssured** (API testing)
- **JUnit 5** (test framework)
- **Allure JUnit 5** (reporting)
- **Allure Maven Plugin** (generate HTML report)

---

## 🧪 Running Tests

### Run all tests via Maven:
```bash
mvn clean test
Run a single test class:

mvn -Dtest=CreditCardApiTest test
Expected behavior
CreditCardApiTest tests the /api/v2/creditCards endpoint.

Validates:

HTTP status code (200)

Response status field ("OK")

Response data array size

Non-null credit card fields (type, number, expiration, owner)

📊 Allure Report
1. Generate report via Maven plugin:

mvn allure:serve
Opens a web server with the Allure report in your browser.

Shows test cases, their status, severity, and more.

2. Generate report manually (optional):

mvn clean test
allure generate target/allure-results --clean -o target/allure-report
allure open target/allure-report
Note: Make sure target/allure-results exists. If missing, check that tests are annotated correctly with Allure (@Epic, @Feature, @Story, etc.)

💳 API Example Response
Endpoint: GET /api/v2/creditCards?_quantity=1

{
  "status": "OK",
  "code": 200,
  "locale": "en_US",
  "total": 1,
  "data": [
    {
      "type": "Visa",
      "number": "5523937965064660",
      "expiration": "01/28",
      "owner": "Mariano Anderson"
    }
  ]
}
⚡ Notes
Allure version in pom.xml should match the allure-junit5 dependency.

If you get errors like Unrecognized field "testCaseName", make sure Allure CLI and plugin versions are compatible.

Tests are designed to be idempotent; calling _quantity=1 or _quantity=3 multiple times should not affect test results.

📝 References
FakerAPI Documentation

RestAssured Documentation

JUnit 5 Documentation

Allure Framework

---

# FakerAPI Automation Tests

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com/username/repo)
[![Java Version](https://img.shields.io/badge/java-11-blue)](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html)
[![Maven](https://img.shields.io/badge/maven-3.9+-blue)](https://maven.apache.org/)

Automated API tests for [FakerAPI](https://fakerapi.it/en) using **Java**, **RestAssured**, **JUnit 5**, and **Allure**.

---

## Project Structure

Automation_Api/
├─ src/main/java/client/
│ └─ CreditCardClient.java # API client for /creditCards endpoint
├─ src/test/java/tests/
│ └─ CreditCardApiTest.java # JUnit 5 test cases
├─ src/test/java/utils/
│ └─ BaseTest.java # Base setup class (if needed)
├─ pom.xml # Maven dependencies & plugins
└─ README.md



---

## Prerequisites

- Java 11
- Maven 3.9+
- Internet connection to access FakerAPI
- Optional: Allure CLI for report generation

---

## API Tested

**Endpoint:** `/api/v2/creditCards?_quantity={n}`

**Sample Response (`_quantity=1`):**
```json
{
  "status": "OK",
  "code": 200,
  "locale": "en_US",
  "total": 1,
  "data": [
    {
      "type": "Visa",
      "number": "5523937965064660",
      "expiration": "01/28",
      "owner": "Mariano Anderson"
    }
  ]
}
How Tests Work
CreditCardClient handles API calls using RestAssured:


public Response getCreditCards(int quantity) {
    return given()
        .queryParam("_quantity", quantity)
        .when()
        .get("/api/v2/creditCards");
}
CreditCardApiTest validates:

HTTP status code (200)

Response status field ("OK")

Array size (data.size()) matches requested quantity

Non-null credit card fields (type, number, expiration, owner)

Example Tests:


// Single credit card
creditCardClient.getCreditCards(1)
    .then()
    .statusCode(200)
    .body("data.size()", equalTo(1));

// Multiple credit cards
creditCardClient.getCreditCards(3)
    .then()
    .statusCode(200)
    .body("data.size()", equalTo(3));
Tests use Allure annotations:

@Epic, @Feature, @Story, @Severity for reporting.

Running Tests

# Run all tests
mvn clean test

# Run a specific test class
mvn -Dtest=CreditCardApiTest test
Allure Report
1. Generate & serve report via Maven:

mvn allure:serve
Opens a local web server with the interactive Allure report.

2. Generate report manually:

mvn clean test
allure generate target/allure-results --clean -o target/allure-report
allure open target/allure-report
⚠️ Make sure target/allure-results exists. If missing, check that tests are correctly annotated and executed.

Notes
Allure version in pom.xml must match allure-junit5 dependency.

Tests are idempotent and can be run multiple times without changing API state.

Compatible with Java 11 and Maven 3.9+.

References
FakerAPI Documentation

RestAssured

JUnit 5

Allure Framework
