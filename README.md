# Swag Labs E-Commerce Testing Project

## 1. Project Overview

This project focuses on testing the Swag Labs e-commerce web application using manual and automation testing approaches.

The objective is to verify the application's functionality, identify potential defects, and validate its main e-commerce workflows.

## 2. Application Under Test

- **Application Name:** Swag Labs
- **Application URL:** https://www.saucedemo.com/
- **Application Type:** E-Commerce Web Application

## 3. Project Objectives

- Verify the main application features.
- Identify and document defects.
- Validate the complete e-commerce user journey.
- Apply manual and automation testing techniques.
- Improve test coverage and application quality.

## 4. Testing Scope

The project covers the following modules:

1. Login
2. Products
3. Product Details
4. Shopping Cart
5. Checkout
6. Order Overview
7. Order Confirmation
8. Logout

### Out of Scope

- Payment Gateway Integration
- Backend Database Testing
- Performance and Load Testing
- Security Penetration Testing

## 5. Testing Types

- Functional Testing
- UI Testing
- Positive Testing
- Negative Testing
- Boundary Value Analysis
- Regression Testing
- Smoke Testing
- Manual Testing
- Automation Testing

## 6. Tools & Technologies

| Tool / Technology | Purpose |
|---|---|
| Selenium WebDriver | Browser automation |
| Java JDK 21 | Programming language |
| TestNG | Testing framework |
| Apache Maven | Build and test execution |
| Google Chrome | Test browser |
| Git | Version control |
| GitHub | Source code repository |
| PowerShell | Command-line operations |

## 7. Manual Testing

Manual testing documentation includes:

- Application Analysis
- Requirements Documentation
- Test Plan
- Requirements Traceability Matrix (RTM)
- Test Scenarios for all eight modules
- Test Cases for all eight modules
- Exploratory Testing Report

## 8. Automation Testing

Automation testing is implemented using Selenium WebDriver with Java and TestNG.

### Implemented Automation Modules

| Test Class | Test Cases | Result |
|---|---:|---|
| LoginTest | 7 | Passed |
| ProductsTest | 8 | Passed |
| ProductDetailsTest | 7 | Passed |
| **Total** | **22** | **22 Passed** |

### Latest Confirmed Execution Results

- **Total Tests:** 22
- **Passed:** 22
- **Failed:** 0
- **Skipped:** 0
- **Pass Rate:** 100%

These results represent the latest confirmed execution of the three implemented automation modules. Other modules are planned for future automation.

## 9. Project Structure

```text
swaglabs-ecommerce-testing-project/
|
|-- README.md
|-- .gitignore
|
|-- Documentation/
|   |-- Application-Analysis.md
|   |-- Requirements.md
|   |-- RTM.md
|   |-- Test-Plan.md
|
|-- Manual-Testing/
|   |-- Test-Cases/
|   |   |-- Checkout-Test-Cases.md
|   |   |-- Login-Test-Cases.md
|   |   |-- Logout-Test-Cases.md
|   |   |-- Order-Confirmation-Test-Cases.md
|   |   |-- Order-Overview-Test-Cases.md
|   |   |-- Product-Details-Test-Cases.md
|   |   |-- Products-Test-Cases.md
|   |   |-- Shopping-Cart-Test-Cases.md
|   |
|   |-- Test-Scenarios/
|       |-- Checkout-Test-Scenarios.md
|       |-- Login-Test-Scenarios.md
|       |-- Logout-Test-Scenarios.md
|       |-- Order-Confirmation-Test-Scenarios.md
|       |-- Order-Overview-Test-Scenarios.md
|       |-- Product-Details-Test-Scenarios.md
|       |-- Products-Test-Scenarios.md
|       |-- Shopping-Cart-Test-Scenarios.md
|
|-- Bug-Reports/
|   |-- Reported-Bugs/
|       |-- SauceDemo-Exploratory-Test-Report.md
|
|-- Automation-Testing/
    |-- pom.xml
    |-- Automation-Progress-Log.md
    |
    |-- src/
        |-- test/
            |-- java/
                |-- tests/
                    |-- LoginTest.java
                    |-- ProductsTest.java
                    |-- ProductDetailsTest.java
```

## 10. Running Automation Tests

### Prerequisites

Make sure the following tools are installed:

- Java JDK 21
- Apache Maven
- Google Chrome

### Run All Implemented Tests

Navigate to the Automation-Testing directory and execute:

```bash
mvn clean test
```

### Run Individual Test Classes

```bash
mvn -Dtest=LoginTest test
mvn -Dtest=ProductsTest test
mvn -Dtest=ProductDetailsTest test
```

## 11. Current Project Status

- [x] Repository Setup
- [x] Application Analysis
- [x] Requirements Documentation
- [x] Test Planning
- [x] Requirements Traceability Matrix
- [x] Manual Test Scenarios
- [x] Manual Test Cases
- [x] Login Automation
- [x] Products Automation
- [x] Product Details Automation
- [ ] Remaining Modules Automation
- [ ] Complete Regression Testing
- [ ] Final Test Documentation Review

## 12. Future Improvements

- Extend automation coverage to the remaining modules.
- Improve test organization and maintainability.
- Add automated test reporting.
- Integrate the project with a CI/CD pipeline.

---

**Project Status:** In Progress