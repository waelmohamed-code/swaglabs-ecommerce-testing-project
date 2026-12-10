# Checkout Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Checkout module of the Swag Labs demo e-commerce application.

The test scenarios are derived from the functional requirements defined in the Requirements Documentation.

## 2. Test Scenarios

| Scenario ID | Test Scenario | Requirement ID | Expected Result |
|---|---|---|---|
| TS-CHECKOUT-001 | Verify that users can access the Checkout page from the shopping cart. | FR-028 | The system should navigate to the Checkout page. |
| TS-CHECKOUT-002 | Verify that users can enter their first name on the Checkout page. | FR-029 | The system should accept the entered first name. |
| TS-CHECKOUT-003 | Verify that users can enter their last name on the Checkout page. | FR-030 | The system should accept the entered last name. |
| TS-CHECKOUT-004 | Verify that users can enter their postal code on the Checkout page. | FR-031 | The system should accept the entered postal code. |
| TS-CHECKOUT-005 | Verify that the system prevents users from proceeding when the first name field is empty. | FR-032 | The system should prevent progression and display an appropriate validation message. |
| TS-CHECKOUT-006 | Verify that the system prevents users from proceeding when the last name field is empty. | FR-033 | The system should prevent progression and display an appropriate validation message. |
| TS-CHECKOUT-007 | Verify that the system prevents users from proceeding when the postal code field is empty. | FR-034 | The system should prevent progression and display an appropriate validation message. |
| TS-CHECKOUT-008 | Verify that users can proceed to the Order Overview page after entering all required checkout information. | FR-035 | The system should navigate to the Order Overview page. |
| TS-CHECKOUT-009 | Verify that users can cancel the checkout process and return to the shopping cart. | FR-036 | The system should navigate back to the Shopping Cart page. |

## 3. Test Scenario Summary

- Total Test Scenarios: 9
- Covered Module: Checkout
- Related Functional Requirements: FR-028 to FR-036

## 4. Notes

- These are high-level test scenarios, not detailed test cases.
- Each required checkout field is covered by separate positive and negative scenarios.
- Empty field validation is tested independently for the first name, last name, and postal code fields.
- Detailed test steps and test data will be documented in the Test Cases documentation.
- Test execution results will be recorded during the test execution phase.
