# Products Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Products / Inventory module of the Swag Labs demo e-commerce application.

The test scenarios are derived from the functional requirements defined in the Requirements Documentation.

## 2. Test Scenarios

| Scenario ID | Test Scenario | Requirement ID | Expected Result |
|---|---|---|---|
| TS-PRODUCTS-001 | Verify that the Products page displays the available products after successful login. | FR-006 | The system should display the available products on the Products page. |
| TS-PRODUCTS-002 | Verify that each product displays its name, image, and price. | FR-007 | The system should display the correct name, image, and price for each product. |
| TS-PRODUCTS-003 | Verify that products can be sorted by name in ascending order (A to Z). | FR-008 | Products should be displayed in alphabetical order, from A to Z. |
| TS-PRODUCTS-004 | Verify that products can be sorted by name in descending order (Z to A). | FR-009 | Products should be displayed in reverse alphabetical order, from Z to A. |
| TS-PRODUCTS-005 | Verify that products can be sorted by price in ascending order (low to high). | FR-010 | Products should be displayed from the lowest price to the highest price. |
| TS-PRODUCTS-006 | Verify that products can be sorted by price in descending order (high to low). | FR-011 | Products should be displayed from the highest price to the lowest price. |
| TS-PRODUCTS-007 | Verify that a product can be added to the shopping cart directly from the Products page. | FR-012 | The selected product should be added to the shopping cart, and the cart item count should be updated accordingly. |
| TS-PRODUCTS-008 | Verify that a product can be removed from the shopping cart directly from the Products page. | FR-012 | The selected product should be removed from the shopping cart, and the cart item count should be updated accordingly. |

## 3. Test Scenario Summary

- Total Test Scenarios: 8
- Covered Module: Products / Inventory
- Related Functional Requirements: FR-006 to FR-012

## 4. Notes

- These are high-level test scenarios, not detailed test cases.
- Sorting scenarios cover both ascending and descending order for product names and prices.
- Add-to-cart and remove-from-cart actions are covered separately.
- Detailed test steps and test data will be documented in the Test Cases documentation.
- Test execution results will be recorded during the test execution phase.
