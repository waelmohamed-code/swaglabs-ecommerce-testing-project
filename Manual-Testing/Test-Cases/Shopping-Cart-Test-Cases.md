# Shopping Cart Test Cases

## 1. Introduction

This document contains detailed test cases for the Shopping Cart module of the Swag Labs application.

The test cases are derived from the previously defined Shopping Cart Test Scenarios and are designed to verify cart access, product display, product removal, cart updates, and navigation functionality.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual Testing

## 3. Preconditions

- The user has valid login credentials.
- The user is logged in successfully.
- The Products page is displayed.

## 4. Test Cases

### TC-CART-001: Open Shopping Cart

- **Test Scenario ID:** TS-CART-001
- **Preconditions:** The user is logged in and the Products page is displayed.

**Test Steps:**

1. Click the shopping cart icon.
2. Observe the displayed page.

**Expected Result:**

The application should navigate to the Shopping Cart page.

---

### TC-CART-002: Verify Added Products Are Displayed in the Cart

- **Test Scenario ID:** TS-CART-002
- **Preconditions:** At least one product has been added to the shopping cart.

**Test Steps:**

1. Add one or more products to the shopping cart.
2. Click the shopping cart icon.
3. Observe the products displayed in the cart.

**Expected Result:**

All products added to the shopping cart should be displayed.

---

### TC-CART-003: Verify Product Information in the Cart

- **Test Scenario ID:** TS-CART-003
- **Preconditions:** The shopping cart contains at least one product.

**Test Steps:**

1. Open the Shopping Cart page.
2. Observe the name of each product.
3. Observe the description of each product.
4. Observe the price of each product.

**Expected Result:**

The shopping cart should display the correct name, description, and price for each added product.

---

### TC-CART-004: Remove a Product from the Shopping Cart

- **Test Scenario ID:** TS-CART-004
- **Preconditions:** The shopping cart contains at least one product.

**Test Steps:**

1. Open the Shopping Cart page.
2. Locate a product in the cart.
3. Click the Remove button for that product.
4. Observe the cart contents.

**Expected Result:**

The selected product should be removed from the shopping cart.

---

### TC-CART-005: Verify Cart Contents After Removing a Product

- **Test Scenario ID:** TS-CART-005
- **Preconditions:** The shopping cart contains at least two products.

**Test Steps:**

1. Open the Shopping Cart page.
2. Note the products currently displayed.
3. Remove one product.
4. Observe the remaining products.

**Expected Result:**

The removed product should no longer appear in the cart, while the other products should remain displayed.

---

### TC-CART-006: Continue Shopping from the Shopping Cart

- **Test Scenario ID:** TS-CART-006
- **Preconditions:** The Shopping Cart page is displayed.

**Test Steps:**

1. Click the Continue Shopping button.
2. Observe the displayed page.

**Expected Result:**

The application should navigate back to the Products page.

---

### TC-CART-007: Proceed to Checkout from the Shopping Cart

- **Test Scenario ID:** TS-CART-007
- **Preconditions:** The Shopping Cart page is displayed and contains at least one product.

**Test Steps:**

1. Click the Checkout button.
2. Observe the displayed page.

**Expected Result:**

The application should navigate to the Checkout Information page.

---

### TC-CART-008: Verify Shopping Cart Item Count

- **Test Scenario ID:** TS-CART-008
- **Preconditions:** The user is logged in and the Products page is displayed.

**Test Steps:**

1. Add one product to the shopping cart.
2. Observe the shopping cart icon and its item count.
3. Add another product.
4. Observe the item count again.
5. Remove one product from the cart.
6. Observe the item count again.

**Expected Result:**

The shopping cart item count should accurately reflect the number of products currently added to the cart after each operation.

---

### TC-CART-009: Verify Empty Shopping Cart When No Products Have Been Added

- **Test Scenario ID:** TS-CART-009
- **Preconditions:** The user is logged in and no products have been added to the shopping cart.

**Test Steps:**

1. Open the Shopping Cart page without adding any products.
2. Observe the cart contents.

**Expected Result:**

The shopping cart should be empty and should not display any products.

---

### TC-CART-010: Verify Empty Shopping Cart After Removing All Products

- **Test Scenario ID:** TS-CART-010
- **Preconditions:** The shopping cart contains one or more products.

**Test Steps:**

1. Open the Shopping Cart page.
2. Remove each product from the cart.
3. Observe the cart contents.

**Expected Result:**

All products should be removed, and the shopping cart should be empty.

---


## 5. Test Execution Results

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-CART-001 | The application should navigate to the Shopping Cart page. | The application successfully navigated to the Shopping Cart page. | Passed | |
| TC-CART-002 | All products added to the shopping cart should be displayed. | All products added to the shopping cart were displayed correctly. | Passed | |
| TC-CART-003 | The shopping cart should display the correct name, description, and price for each added product. | Product names, descriptions, and prices were displayed correctly in the shopping cart. | Passed | |
| TC-CART-004 | The selected product should be removed from the shopping cart. | The selected product was successfully removed from the shopping cart. | Passed | |
| TC-CART-005 | The removed product should no longer appear in the cart, while the other products should remain displayed. | The removed product disappeared from the cart, while the remaining products were displayed correctly. | Passed | |
| TC-CART-006 | The application should navigate back to the Products page. | The application successfully returned to the Products page after clicking Continue Shopping. | Passed | |
| TC-CART-007 | The application should navigate to the Checkout Information page. | The application successfully navigated to the Checkout Information page. | Passed | |
| TC-CART-008 | The shopping cart item count should accurately reflect the number of products currently added to the cart after each operation. | The shopping cart item count was updated correctly after adding and removing products. | Passed | |
| TC-CART-009 | The shopping cart should be empty and should not display any products. | The Shopping Cart page displayed no products when no items had been added. | Passed | |
| TC-CART-010 | All products should be removed, and the shopping cart should be empty. | All products were successfully removed, and the shopping cart contained no products. | Passed | |



## 6. Summary

A total of 10 test cases were executed for the Shopping Cart module.

- Total Test Cases: 10
- Executed: 10
- Passed: 10
- Failed: 0
- Blocked: 0
- Pass Rate: 100%

All executed test cases passed successfully, and the actual results matched the expected results.

No defects were identified during the executed test cases.
