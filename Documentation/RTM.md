# Requirements Traceability Matrix (RTM)

## 1. Introduction

This document defines the traceability between the functional and non-functional requirements of the Swag Labs application and their corresponding test scenarios and test cases.

The Requirements Traceability Matrix (RTM) helps ensure that the defined requirements are linked to appropriate testing activities and that requirement coverage can be monitored throughout the project.

## 2. Objectives

The main objectives of the RTM are to:

- Ensure that every requirement is covered by one or more test scenarios.
- Establish a clear relationship between requirements and test cases.
- Identify requirements that have not been covered by testing.
- Monitor test coverage throughout the project.
- Support requirement verification and test completeness.

## 3. Traceability Matrix

The following matrix establishes traceability between the application requirements, test scenarios, and test cases.

The functional requirements have been mapped to their corresponding test scenarios and test cases.

The non-functional requirements will be mapped after defining their corresponding test scenarios and test cases.

## 4. RTM Table

| Requirement ID | Requirement Description | Test Scenario ID | Test Case ID | Coverage Status |
|---|---|---|---|---|
| FR-001 | The system shall allow users to log in using valid credentials. | TS-LOGIN-001 | TC-LOGIN-001 | Covered |
| FR-002 | The system shall prevent login using invalid credentials. | TS-LOGIN-002 | TC-LOGIN-002 | Covered |
| FR-003 | The system shall display an error message when invalid login credentials are entered. | TS-LOGIN-003 | TC-LOGIN-003 | Covered |
| FR-004 | The system shall prevent login when the username field is empty. | TS-LOGIN-004 | TC-LOGIN-004 | Covered |
| FR-005 | The system shall prevent login when the password field is empty. | TS-LOGIN-005 | TC-LOGIN-005 | Covered |
| FR-055 | The system shall prevent locked-out users from logging in. | TS-LOGIN-007 | TC-LOGIN-007 | Covered |
| FR-006 | The system shall display the available products. | TS-PRODUCTS-001 | TC-PRODUCTS-001 | Covered |
| FR-007 | The system shall display product names, images, and prices. | TS-PRODUCTS-002 | TC-PRODUCTS-002 | Covered |
| FR-008 | The system shall allow users to sort products by name in ascending order. | TS-PRODUCTS-003 | TC-PRODUCTS-003 | Covered |
| FR-009 | The system shall allow users to sort products by name in descending order. | TS-PRODUCTS-004 | TC-PRODUCTS-004 | Covered |
| FR-010 | The system shall allow users to sort products by price in ascending order. | TS-PRODUCTS-005 | TC-PRODUCTS-005 | Covered |
| FR-011 | The system shall allow users to sort products by price in descending order. | TS-PRODUCTS-006 | TC-PRODUCTS-006 | Covered |
| FR-012 | The system shall allow users to add and remove products from the cart directly from the Products page and update the cart item count accordingly. | TS-PRODUCTS-007, TS-PRODUCTS-008 | TC-PRODUCTS-007, TC-PRODUCTS-008 | Covered |
| FR-013 | The system shall allow users to open a product details page by clicking the product name. | TS-PRODUCT-DETAILS-001 | TC-PRODUCT-DETAILS-001 | Covered |
| FR-014 | The system shall allow users to open a product details page by clicking the product image. | TS-PRODUCT-DETAILS-002 | TC-PRODUCT-DETAILS-002 | Covered |
| FR-015 | The system shall display the selected product name, description, image, and price on the product details page. | TS-PRODUCT-DETAILS-003 | TC-PRODUCT-DETAILS-003 | Covered |
| FR-016 | The system shall allow users to add or remove a product from the cart on the product details page. | TS-PRODUCT-DETAILS-005, TS-PRODUCT-DETAILS-006 | TC-PRODUCT-DETAILS-005, TC-PRODUCT-DETAILS-006 | Covered |
| FR-017 | The system shall allow users to return to the Products page from the product details page. | TS-PRODUCT-DETAILS-007 | TC-PRODUCT-DETAILS-007 | Covered |
| FR-018 | The system shall display the correct product information when a product is selected. | TS-PRODUCT-DETAILS-004 | TC-PRODUCT-DETAILS-004 | Covered |
| FR-019 | The system shall allow users to open the shopping cart. | TS-CART-001 | TC-CART-001 | Covered |
| FR-020 | The system shall display all products added to the shopping cart. | TS-CART-002 | TC-CART-002 | Covered |
| FR-021 | The system shall display the name, description, and price of each product in the shopping cart. | TS-CART-003 | TC-CART-003 | Covered |
| FR-022 | The system shall allow users to remove products from the shopping cart. | TS-CART-004 | TC-CART-004 | Covered |
| FR-023 | The system shall update the shopping cart contents after a product is removed. | TS-CART-005 | TC-CART-005 | Covered |
| FR-024 | The system shall allow users to continue shopping from the shopping cart. | TS-CART-006 | TC-CART-006 | Covered |
| FR-025 | The system shall allow users to proceed to checkout from the shopping cart. | TS-CART-007 | TC-CART-007 | Covered |
| FR-026 | The system shall display the correct number of items in the shopping cart. | TS-CART-008 | TC-CART-008 | Covered |
| FR-027 | The system shall display an empty shopping cart when no products have been added or all products have been removed. | TS-CART-009, TS-CART-010 | TC-CART-009, TC-CART-010 | Covered |
| FR-028 | The system shall allow users to access the Checkout page from the shopping cart. | TS-CHECKOUT-001 | TC-CHECKOUT-001 | Covered |
| FR-029 | The system shall allow users to enter their first name on the Checkout page. | TS-CHECKOUT-002 | TC-CHECKOUT-002 | Covered |
| FR-030 | The system shall allow users to enter their last name on the Checkout page. | TS-CHECKOUT-003 | TC-CHECKOUT-003 | Covered |
| FR-031 | The system shall allow users to enter their postal code on the Checkout page. | TS-CHECKOUT-004 | TC-CHECKOUT-004 | Covered |
| FR-032 | The system shall prevent users from proceeding when the first name field is empty. | TS-CHECKOUT-005 | TC-CHECKOUT-005 | Covered |
| FR-033 | The system shall prevent users from proceeding when the last name field is empty. | TS-CHECKOUT-006 | TC-CHECKOUT-006 | Covered |
| FR-034 | The system shall prevent users from proceeding when the postal code field is empty. | TS-CHECKOUT-007 | TC-CHECKOUT-007 | Covered |
| FR-035 | The system shall allow users to proceed to the Order Overview page after entering the required checkout information. | TS-CHECKOUT-008 | TC-CHECKOUT-008 | Covered |
| FR-036 | The system shall allow users to cancel the checkout process and return to the shopping cart. | TS-CHECKOUT-009 | TC-CHECKOUT-009 | Covered |
| FR-037 | The system shall display all selected products on the Order Overview page. | TS-ORDER-OVERVIEW-001 | TC-ORDER-OVERVIEW-001 | Covered |
| FR-038 | The system shall display the name and price of each selected product on the Order Overview page. | TS-ORDER-OVERVIEW-002 | TC-ORDER-OVERVIEW-002 | Covered |
| FR-039 | The system shall calculate and display the correct item subtotal. | TS-ORDER-OVERVIEW-003 | TC-ORDER-OVERVIEW-003 | Covered |
| FR-040 | The system shall calculate and display the correct tax amount. | TS-ORDER-OVERVIEW-004 | TC-ORDER-OVERVIEW-004 | Covered |
| FR-041 | The system shall calculate and display the correct order total. | TS-ORDER-OVERVIEW-005 | TC-ORDER-OVERVIEW-005 | Covered |
| FR-042 | The system shall allow users to complete the purchase by clicking the Finish button. | TS-ORDER-OVERVIEW-006 | TC-ORDER-OVERVIEW-006 | Covered |
| FR-043 | The system shall allow users to cancel the order and return to the Products page. | TS-ORDER-OVERVIEW-007 | TC-ORDER-OVERVIEW-007 | Covered |
| FR-044 | The system shall display the Order Confirmation page after a successful purchase. | TS-ORDER-CONFIRMATION-001 | TC-ORDER-CONFIRMATION-001 | Covered |
| FR-045 | The system shall display a success message after the order is completed. | TS-ORDER-CONFIRMATION-002 | TC-ORDER-CONFIRMATION-002 | Covered |
| FR-046 | The system shall display the available order completion details, including the confirmation message and any order status information provided by the application. | TS-ORDER-CONFIRMATION-003 | TC-ORDER-CONFIRMATION-003 | Covered |
| FR-047 | The system shall provide a Back Home button on the Order Confirmation page. | TS-ORDER-CONFIRMATION-004 | TC-ORDER-CONFIRMATION-004 | Covered |
| FR-048 | The system shall allow users to return to the Products page by clicking the Back Home button. | TS-ORDER-CONFIRMATION-005 | TC-ORDER-CONFIRMATION-005 | Covered |
| FR-049 | The system shall clear all purchased items from the shopping cart after a successful purchase. | TS-ORDER-CONFIRMATION-006 | TC-ORDER-CONFIRMATION-006 | Covered |
| FR-050 | The system shall include a Logout option in the application menu. | TS-LOGOUT-001 | TC-LOGOUT-001 | Covered |
| FR-051 | The system shall allow users to log out of the application. | TS-LOGOUT-002 | TC-LOGOUT-002 | Covered |
| FR-052 | The system shall redirect users to the Login page after logout. | TS-LOGOUT-003 | TC-LOGOUT-003 | Covered |
| FR-053 | The system shall terminate the user's session after logout. | TS-LOGOUT-004 | TC-LOGOUT-004 | Covered |
| FR-054 | The system shall prevent users from accessing protected pages after logout. | TS-LOGOUT-005 | TC-LOGOUT-005 | Covered |

## 5. Non-Functional Requirements

| Requirement ID | Requirement Description | Test Scenario ID | Test Case ID | Coverage Status |
|---|---|---|---|---|
| NFR-001 | The application should provide a consistent and understandable user interface. | TBD | TBD | Not Covered Yet |
| NFR-002 | The application should display clear validation and error messages. | TBD | TBD | Not Covered Yet |
| NFR-003 | The application should allow users to navigate between the main application pages without unexpected errors. | TBD | TBD | Not Covered Yet |

## 6. RTM Summary

The Requirements Traceability Matrix currently includes:

- 54 Functional Requirements (FRs).
- 3 Non-Functional Requirements (NFRs).
- 57 Total Requirements.

### Functional Requirements Coverage

- Total Functional Requirements: 54
- Requirements Mapped to Test Scenarios: 54
- Requirements Mapped to Test Cases: 54
- Functional Requirements Traceability Coverage: 100%

### Non-Functional Requirements Coverage

- Total Non-Functional Requirements: 3
- Requirements Mapped to Test Scenarios: 0
- Requirements Mapped to Test Cases: 0
- Coverage Status: Not Covered Yet

Non-Functional Requirements coverage will be updated after defining the corresponding test scenarios and test cases.

**Note:** The Covered status indicates that a requirement is linked to corresponding test scenarios and test cases. It does not necessarily mean that the related test cases have been executed successfully.
