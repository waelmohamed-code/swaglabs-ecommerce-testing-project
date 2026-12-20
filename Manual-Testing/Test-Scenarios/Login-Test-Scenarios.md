# Login Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Login module of the Swag Labs demo e-commerce application.

The test scenarios are derived from the functional requirements defined in the Requirements Documentation.

## 2. Test Scenarios

| Scenario ID | Test Scenario | Requirement ID | Expected Result |
|---|---|---|---|
| TS-LOGIN-001 | Verify that a user can log in using valid credentials. | FR-001 | The user should be successfully logged in and redirected to the Products page. |
| TS-LOGIN-002 | Verify that the system prevents login when invalid credentials are entered. | FR-002 | The user should not be allowed to log in. |
| TS-LOGIN-003 | Verify that an appropriate error message is displayed when invalid credentials are entered. | FR-003 | The system should display a clear error message. |
| TS-LOGIN-004 | Verify that the system prevents login when the username field is empty. | FR-004 | The user should not be allowed to log in, and an appropriate validation message should be displayed. |
| TS-LOGIN-005 | Verify that the system prevents login when the password field is empty. | FR-005 | The user should not be allowed to log in, and an appropriate validation message should be displayed. |
| TS-LOGIN-006 | Verify that the system prevents login when both username and password fields are empty. | FR-004, FR-005 | The user should not be allowed to log in, and a username validation message should be displayed. |
| TS-LOGIN-007 | Verify that the system prevents a locked-out user from logging in. | FR-055 | The user should not be allowed to log in, and a locked-out account error message should be displayed. |

## 3. Test Scenario Summary

- Total Test Scenarios: 5
- Covered Module: Login
- Related Functional Requirements: FR-001 to FR-005

## 4. Notes

- These are high-level test scenarios, not detailed test cases.
- Detailed test steps and test data will be documented separately in the Test Cases documentation.
- Test execution results will be recorded during the test execution phase.
