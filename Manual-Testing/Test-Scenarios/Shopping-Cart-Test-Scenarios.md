# Shopping Cart Test Scenarios

## 1. Introduction

This document contains the test scenarios for the Shopping Cart module of the Swag Labs demo e-commerce application.

The test scenarios are derived from the functional requirements defined in the Requirements Documentation.

## 2. Test Scenarios

| Scenario ID | Test Scenario | Requirement ID | Expected Result |
|---|---|---|---|
| TS-CART-001 | Verify that users can open the shopping cart. | FR-019 | The system should open the Shopping Cart page. |
| TS-CART-002 | Verify that all products added to the cart are displayed. | FR-020 | The system should display all products added to the shopping cart. |
| TS-CART-003 | Verify that each cart item displays its name, description, and price. | FR-021 | The system should display the correct name, description, and price for each product. |
| TS-CART-004 | Verify that users can remove products from the shopping cart. | FR-022 | The selected product should be removed from the shopping cart. |
| TS-CART-005 | Verify that the shopping cart contents are updated after a product is removed. | FR-023 | The removed product should no longer appear in the shopping cart. |
| TS-CART-006 | Verify that users can continue shopping from the shopping cart. | FR-024 | The system should navigate back to the Products page. |
| TS-CART-007 | Verify that users can proceed to checkout from the shopping cart. | FR-025 | The system should navigate to the Checkout page. |
| TS-CART-008 | Verify that the shopping cart displays the correct item count. | FR-026 | The cart item count should match the number of products added to the cart. |
| TS-CART-009 | Verify that the shopping cart is empty when no products have been added. | FR-027 | The shopping cart should display no products. |
| TS-CART-010 | Verify that the shopping cart is empty after all products have been removed. | FR-027 | The shopping cart should display no products after all items are removed. |

## 3. Test Scenario Summary

- Total Test Scenarios: 10
- Covered Module: Shopping Cart
- Related Functional Requirements: FR-019 to FR-027

## 4. Notes

- These are high-level test scenarios, not detailed test cases.
- Empty cart conditions are covered in two different scenarios: when no products have been added and when all products have been removed.
- Detailed test steps and test data will be documented in the Test Cases documentation.
- Test execution results will be recorded during the test execution phase.
