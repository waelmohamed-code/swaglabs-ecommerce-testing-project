
# Order Confirmation Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Order Confirmation module of the Swag Labs demo e-commerce application.

The purpose of these scenarios is to verify that the application displays the correct confirmation information after a successful purchase and allows users to return to the Products page.

## 2. Test Scenarios

| Test Scenario ID | Test Scenario Description | Expected Result | Related Requirement ID |
|---|---|---|---|
| TS-ORDER-CONFIRMATION-001 | Verify that the Order Confirmation page is displayed after a successful purchase. | The application should display the Order Confirmation page after completing the purchase. | FR-044 |
| TS-ORDER-CONFIRMATION-002 | Verify that a success message is displayed after completing the order. | The application should display a clear order success message. | FR-045 |
| TS-ORDER-CONFIRMATION-003 | Verify that the order completion details are displayed correctly. | The application should display the available order completion information and status. | FR-046 |
| TS-ORDER-CONFIRMATION-004 | Verify that the Back Home button is displayed on the Order Confirmation page. | The Back Home button should be visible and available to the user. | FR-047 |
| TS-ORDER-CONFIRMATION-005 | Verify that clicking the Back Home button returns the user to the Products page. | The application should redirect the user to the Products page. | FR-048 |
| TS-ORDER-CONFIRMATION-006 | Verify that all purchased items are cleared from the shopping cart after a successful purchase. | The shopping cart should be empty after the purchase is completed. | FR-049 |

## 3. Test Scenarios Summary

- Total Test Scenarios: 6
- Covered Requirements: FR-044 to FR-049
- Module: Order Confirmation

## 4. Notes

- These scenarios cover the main functionalities of the Order Confirmation module.
- A successful purchase must be completed before executing these scenarios.
- Detailed test steps and test data will be defined in the Test Cases documentation.
