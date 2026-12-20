# Requirements Documentation

## 1. Introduction

This document defines the functional requirements of the Swag Labs demo e-commerce application.

The requirements are derived from the application analysis and initial exploration of the application.

Each requirement is assigned a unique identifier to support traceability throughout the testing process.

## 2. Scope

This document focuses on the functional requirements of the main application modules, including:

- Login
- Products / Inventory
- Product Details
- Shopping Cart
- Checkout
- Order Overview
- Order Confirmation
- Logout

These requirements will serve as the basis for test scenario design, test case development, and requirements traceability.

## 3. Functional Requirements

### 3.1 Login Module

| Requirement ID | Requirement Description |
|---|---|
| FR-001 | The system shall allow users to log in using valid username and password credentials. |
| FR-002 | The system shall prevent users from logging in when an invalid username or password is entered. |
| FR-003 | The system shall display an appropriate error message when invalid login credentials are provided. |
| FR-004 | The system shall prevent users from logging in when the username field is empty. |
| FR-005 | The system shall prevent users from logging in when the password field is empty. |
| FR-055 | The system shall prevent locked-out users from logging in. |


### 3.2 Products / Inventory Module

| Requirement ID | Requirement Description |
|---|---|
| FR-006 | The system shall display the available products on the Products page. |
| FR-007 | The system shall display the name, image, and price of each product. |
| FR-008 | The system shall allow users to sort products by name in ascending and descending order. |
| FR-009 | The system shall allow users to sort products by price in ascending and descending order. |
| FR-010 | The system shall allow users to add products to the shopping cart. |
| FR-011 | The system shall allow users to remove products from the shopping cart directly from the Products page. |
| FR-012 | The system shall update the shopping cart item count when products are added or removed. |


### 3.3 Product Details Module

| Requirement ID | Requirement Description |
|---|---|
| FR-013 | The system shall allow users to open the details page of a selected product by clicking its name. |
| FR-014 | The system shall allow users to open the details page of a selected product by clicking its image. |
| FR-015 | The system shall display the selected product's name, description, image, and price on the Product Details page. |
| FR-016 | The system shall allow users to add the selected product to the shopping cart from the Product Details page. |
| FR-017 | The system shall allow users to remove the selected product from the shopping cart from the Product Details page. |
| FR-018 | The system shall allow users to navigate back to the Products page from the Product Details page. |


### 3.4 Shopping Cart Module

| Requirement ID | Requirement Description |
|---|---|
| FR-019 | The system shall allow users to open the Shopping Cart page. |
| FR-020 | The system shall display all products added to the shopping cart. |
| FR-021 | The system shall display the name, description, and price of each product in the shopping cart. |
| FR-022 | The system shall allow users to remove products from the shopping cart. |
| FR-023 | The system shall update the shopping cart contents after a product is removed. |
| FR-024 | The system shall allow users to return to the Products page using the Continue Shopping option. |
| FR-025 | The system shall allow users to proceed to checkout using the Checkout option. |
| FR-026 | The system shall display the correct shopping cart item count. |
| FR-027 | The system shall display an empty shopping cart when no products have been added or all products have been removed. |


### 3.5 Checkout Module

| Requirement ID | Requirement Description |
|---|---|
| FR-028 | The system shall allow users to access the Checkout page from the Shopping Cart page. |
| FR-029 | The system shall allow users to enter their first name. |
| FR-030 | The system shall allow users to enter their last name. |
| FR-031 | The system shall allow users to enter their ZIP/Postal Code. |
| FR-032 | The system shall prevent users from proceeding when the first name field is empty. |
| FR-033 | The system shall prevent users from proceeding when the last name field is empty. |
| FR-034 | The system shall prevent users from proceeding when the ZIP/Postal Code field is empty. |
| FR-035 | The system shall allow users to proceed to the Order Overview page after entering the required information. |
| FR-036 | The system shall allow users to cancel the checkout process and return to the Shopping Cart page. |


### 3.6 Order Overview Module

| Requirement ID | Requirement Description |
|---|---|
| FR-037 | The system shall display all selected products on the Order Overview page. |
| FR-038 | The system shall display the correct name and price of each selected product. |
| FR-039 | The system shall calculate and display the item subtotal correctly. |
| FR-040 | The system shall calculate and display the applicable tax correctly. |
| FR-041 | The system shall calculate and display the final order total correctly. |
| FR-042 | The system shall allow users to complete the purchase using the Finish button. |
| FR-043 | The system shall allow users to cancel the checkout process and return to the Products page. |


### 3.7 Order Confirmation Module

| Requirement ID | Requirement Description |
|---|---|
| FR-044 | The system shall display the Order Confirmation page after a successful purchase. |
| FR-045 | The system shall display a confirmation message indicating that the order has been successfully completed. |
| FR-046 | The system shall display the order completion details, including the confirmation message and order status. |
| FR-047 | The system shall provide a Back Home button on the Order Confirmation page. |
| FR-048 | The system shall allow users to return to the Products page using the Back Home button. |
| FR-049 | The system shall clear all purchased items from the shopping cart after a successful purchase. |


### 3.8 Logout Module

| Requirement ID | Requirement Description |
|---|---|
| FR-050 | The system shall provide a navigation menu containing a Logout option. |
| FR-051 | The system shall allow users to log out of the application. |
| FR-052 | The system shall redirect users to the Login page after logging out. |
| FR-053 | The system shall terminate the user's current session after logout. |
| FR-054 | The system shall prevent users from accessing protected application pages after logging out. |


## 4. Non-Functional Requirements

The following non-functional requirements describe general quality expectations for the Swag Labs application.

| Requirement ID | Requirement Description |
|---|---|
| NFR-001 | The application should provide a consistent and understandable user interface across its main pages. |
| NFR-002 | The application should display clear and understandable validation and error messages. |
| NFR-003 | The application should allow users to navigate between its main pages without unexpected errors. |



## 5. Requirements Summary

This document defines the initial functional and non-functional requirements of the Swag Labs application.

The functional requirements cover the main application modules, from user login and product browsing to checkout, order confirmation, and logout.

The non-functional requirements describe general expectations related to usability, error messages, and navigation.

These requirements will be used as a reference for preparing the Requirements Traceability Matrix (RTM), designing test scenarios, and developing detailed test cases.

**Document Status:** Initial Requirements Documentation

**Next Step:** Test Plan Documentation
