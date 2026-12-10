
# Order Overview Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Order Overview module of the Swag Labs demo e-commerce application.

The purpose of these scenarios is to verify that selected products and order details are displayed correctly before completing the purchase.

## 2. Test Scenarios

| Test Scenario ID | Test Scenario Description | Expected Result | Related Requirement ID |
|---|---|---|---|
| TS-ORDER-OVERVIEW-001 | Verify that all selected products are displayed on the Order Overview page. | All products selected during the shopping process should be displayed correctly. | FR-037 |
| TS-ORDER-OVERVIEW-002 | Verify that the name and price of each selected product are displayed correctly. | Each selected product should display its correct name and price. | FR-038 |
| TS-ORDER-OVERVIEW-003 | Verify that the item subtotal is calculated and displayed correctly. | The displayed item subtotal should equal the sum of the selected product prices. | FR-039 |
| TS-ORDER-OVERVIEW-004 | Verify that the tax amount is calculated and displayed correctly. | The displayed tax amount should be calculated correctly based on the order subtotal and the application's tax calculation. | FR-040 |
| TS-ORDER-OVERVIEW-005 | Verify that the order total is calculated and displayed correctly. | The displayed order total should equal the item subtotal plus the tax amount. | FR-041 |
| TS-ORDER-OVERVIEW-006 | Verify that the user can complete the purchase by clicking the Finish button. | The purchase should be completed successfully, and the user should be redirected to the Order Confirmation page. | FR-042 |
| TS-ORDER-OVERVIEW-007 | Verify that the user can cancel the order and return to the Products page. | The user should be redirected to the Products page without completing the purchase. | FR-043 |

## 3. Test Scenarios Summary

- Total Test Scenarios: 7
- Covered Requirements: FR-037 to FR-043
- Module: Order Overview

## 4. Notes

- These scenarios cover the main functionalities of the Order Overview module.
- Detailed test steps and test data will be defined in the Test Cases documentation.
- The accuracy of subtotal, tax, and total calculations will be verified during test execution.
