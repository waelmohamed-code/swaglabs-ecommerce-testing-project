# Test Plan

## 1. Introduction

This document describes the testing strategy and planned activities for the Swag Labs demo e-commerce application.

The purpose of this test plan is to define the testing scope, objectives, approach, test environment, and activities required to evaluate the application's functionality and identify potential defects.

Testing will initially focus on manual testing, followed by automation testing using Selenium WebDriver with Java.

## 2. Test Objectives

The main objectives of testing the Swag Labs application are to:

- Verify that the application functions according to its defined requirements.
- Ensure that users can successfully complete the main e-commerce workflow, from login to order confirmation.
- Verify input validation and error handling across the application.
- Identify and document functional defects and unexpected behavior.
- Verify that the application's main features work correctly after changes or fixes.
- Build a structured set of manual test cases that can later be used for automation testing.

## 3. Test Scope

### 3.1 In Scope

The following application modules and functionalities are included in the testing scope:

- Login and authentication.
- Products listing and sorting.
- Product details.
- Shopping cart management, including adding and removing products.
- Checkout process and input validation.
- Order overview and price calculations.
- Order confirmation.
- Logout functionality.
- Navigation between the main application pages.

### 3.2 Out of Scope

The following areas are excluded from the current testing scope:

- Payment gateway integration and actual payment processing.
- Backend API testing.
- Database testing.
- Performance and load testing.
- Security penetration testing.
- Testing on mobile devices and operating systems other than the selected test environment.


## 4. Test Approach

The testing process will follow a structured approach consisting of the following activities:

### 4.1 Manual Testing

Manual testing will be performed first to verify the application's functionality and identify potential defects without using automation tools.

### 4.2 Functional Testing

Verify that each application feature works according to its defined functional requirements.

### 4.3 UI Testing

Verify that the user interface elements are displayed correctly and behave as expected.

### 4.4 Positive and Negative Testing

- Positive Testing: Verify that the application works correctly when valid data and expected user actions are provided.
- Negative Testing: Verify that the application handles invalid data and unexpected user actions appropriately.

### 4.5 Regression Testing

Re-test previously tested functionalities after changes or bug fixes to ensure that existing features continue to work correctly.

### 4.6 Automation Testing

After completing the initial manual testing activities, selected test cases will be automated using Selenium WebDriver with Java.


## 5. Test Environment

The testing activities will be performed using the following environment:

### 5.1 Application Under Test

- Application Name: Swag Labs
- Application URL: https://www.saucedemo.com/
- Application Type: Demo E-commerce Web Application

### 5.2 Hardware Environment

- Device: HP EliteBook 840 G5 Laptop
- Processor: Intel Core i5 (8th Generation)
- RAM: 8 GB

### 5.3 Software Environment

- Operating System: Windows 11 Pro
- Web Browser: Google Chrome

### 5.4 Testing Tools

The following tools are planned for the testing activities:

- Git and GitHub: Version control and project documentation.
- Selenium WebDriver: Browser automation.
- Java: Programming language for automation scripts.
- TestNG: Test execution and test management.
- Maven: Project build and dependency management.


## 6. Test Data

The following test data will be used during the testing activities:

### 6.1 Login Test Data

- Valid Username: standard_user
- Valid Password: secret_sauce
- Invalid Username: An incorrect username.
- Invalid Password: An incorrect password.
- Empty Credentials: Blank username and password fields.

### 6.2 Checkout Test Data

- First Name: Wael
- Last Name: Mohamed
- Postal Code: 12345

### 6.3 Test Data Considerations

- Valid and invalid data will be used to verify input validation.
- Empty fields will be used to test required field validation.
- Different product selections will be used to verify shopping cart functionality.
- Test data will be selected to support both positive and negative test scenarios.


## 7. Entry Criteria

The following conditions must be met before test execution begins:

- The application under test is accessible and available.
- The application analysis and requirements documentation are completed.
- The test plan is reviewed and finalized.
- Test scenarios and test cases are prepared.
- Required test data is identified and available.
- The test environment and required browser are ready.


## 8. Exit Criteria

The testing activities will be considered complete when the following conditions are met:

- All planned test cases have been executed.
- Test execution results are documented.
- All identified defects are reported and documented.
- Critical and high-priority defects are resolved or properly documented.
- Failed test cases are reviewed and their results are recorded.
- A test summary report is prepared.


## 9. Test Deliverables

The following deliverables will be produced during the testing project:

- Application Analysis Document.
- Requirements Documentation.
- Test Plan Document.
- Test Scenarios.
- Test Cases.
- Requirements Traceability Matrix (RTM).
- Test Execution Results.
- Bug Reports.
- Automation Test Scripts.
- Test Summary Report.


## 10. Roles and Responsibilities

This project will be carried out by a single tester who is responsible for the following activities:

- Analyzing the application and identifying its main functionalities.
- Defining and documenting functional requirements.
- Preparing the test plan, test scenarios, and test cases.
- Executing manual test cases and recording the results.
- Identifying, reporting, and tracking defects.
- Developing and executing automation test scripts.
- Maintaining project documentation and test reports.
- Managing project files and version control using Git and GitHub.


## 11. Risks and Assumptions

### 11.1 Risks

The following risks may affect the testing activities:

- The demo application may become temporarily unavailable.
- Application changes may affect previously tested functionalities.
- Limited access to the application's internal implementation may restrict certain testing activities.
- Browser or environment issues may affect test execution.
- Limited time may affect the completion of planned testing activities.

### 11.2 Assumptions

The following assumptions are considered for this project:

- The Swag Labs demo application will remain accessible during the testing period.
- The application will provide the expected demo functionality.
- Valid test credentials will remain available.
- The selected browser and operating system will be suitable for testing.
- The testing activities will be performed using the documented requirements and test plan.


## 12. Test Plan Summary

This test plan defines the overall testing strategy for the Swag Labs demo e-commerce application.

The project will focus on manual testing of the application's main functionalities, followed by automation testing using Selenium WebDriver with Java.

The testing activities will cover functional requirements, user interface behavior, input validation, and the main e-commerce workflow.

All testing activities, execution results, and identified defects will be documented to ensure a structured and traceable testing process.

This document will serve as the reference for the testing activities throughout the project.
