# Products Test Cases

## 1. Introduction

This document contains detailed test cases for the Products / Inventory module of the Swag Labs application.

The test cases are derived from the previously defined Products Test Scenarios and are designed to verify product display, sorting, and shopping cart functionality on the Products page.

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

### TC-PRODUCTS-001: Verify Products Page Display

- **Test Scenario ID:** TS-PRODUCTS-001
- **Preconditions:** The user is logged in and on the Products page.

**Test Steps:**

1. Observe the Products page.
2. Verify that the available products are displayed.

**Expected Result:**

The Products page should display the available products.

---

### TC-PRODUCTS-002: Verify Product Information Display

- **Test Scenario ID:** TS-PRODUCTS-002
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Observe the displayed products.
2. Check the name of each product.
3. Check the product image.
4. Check the product price.

**Expected Result:**

Each displayed product should have the correct name, image, and price.

---

### TC-PRODUCTS-003: Sort Products by Name in Ascending Order

- **Test Scenario ID:** TS-PRODUCTS-003
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Open the product sorting dropdown.
2. Select Name (A to Z).
3. Observe the order of the displayed products.
4. Verify that product names are sorted alphabetically in ascending order.

**Expected Result:**

Products should be displayed in alphabetical order from A to Z.

---

### TC-PRODUCTS-004: Sort Products by Name in Descending Order

- **Test Scenario ID:** TS-PRODUCTS-004
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Open the product sorting dropdown.
2. Select Name (Z to A).
3. Observe the order of the displayed products.
4. Verify that product names are sorted alphabetically in descending order.

**Expected Result:**

Products should be displayed in alphabetical order from Z to A.

---

### TC-PRODUCTS-005: Sort Products by Price in Ascending Order

- **Test Scenario ID:** TS-PRODUCTS-005
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Open the product sorting dropdown.
2. Select Price (low to high).
3. Observe the order of the displayed products.
4. Verify that product prices are sorted from lowest to highest.

**Expected Result:**

Products should be displayed in ascending order based on their prices, from lowest to highest.

---

### TC-PRODUCTS-006: Sort Products by Price in Descending Order

- **Test Scenario ID:** TS-PRODUCTS-006
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Open the product sorting dropdown.
2. Select Price (high to low).
3. Observe the order of the displayed products.
4. Verify that product prices are sorted from highest to lowest.

**Expected Result:**

Products should be displayed in descending order based on their prices, from highest to lowest.

---

### TC-PRODUCTS-007: Add Product to Cart from Products Page

- **Test Scenario ID:** TS-PRODUCTS-007
- **Preconditions:** The Products page is displayed and the shopping cart is empty.

**Test Steps:**

1. Select an available product.
2. Click its Add to cart button.
3. Observe the button label.
4. Observe the shopping cart icon.

**Expected Result:**

The selected product should be added to the shopping cart, the button label should change to Remove, and the cart item count should increase accordingly.

---

### TC-PRODUCTS-008: Remove Product from Cart from Products Page

- **Test Scenario ID:** TS-PRODUCTS-008
- **Preconditions:** The Products page is displayed and at least one product has already been added to the shopping cart.

**Test Steps:**

1. Locate a product that has already been added to the shopping cart.
2. Click its Remove button.
3. Observe the button label.
4. Observe the shopping cart icon.

**Expected Result:**

The selected product should be removed from the shopping cart, the button label should change to Add to cart, and the cart item count should decrease accordingly.

---


## 5. Test Execution Results

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-PRODUCTS-001 | The Products page should display the available products. | The Products page displayed the available products successfully. | Passed | |
| TC-PRODUCTS-002 | Each displayed product should have the correct name, image, and price. | Product names, images, and prices were displayed correctly. | Passed | |
| TC-PRODUCTS-003 | Products should be displayed in alphabetical order from A to Z. | Products were sorted successfully in alphabetical order from A to Z. | Passed | |
| TC-PRODUCTS-004 | Products should be displayed in alphabetical order from Z to A. | Products were sorted successfully in alphabetical order from Z to A. | Passed | |
| TC-PRODUCTS-005 | Products should be displayed in ascending order based on their prices, from lowest to highest. | Products were sorted successfully by price from lowest to highest. | Passed | |
| TC-PRODUCTS-006 | Products should be displayed in descending order based on their prices, from highest to lowest. | Products were sorted successfully by price from highest to lowest. | Passed | |
| TC-PRODUCTS-007 | The selected product should be added to the shopping cart, the button label should change to Remove, and the cart item count should increase accordingly. | The product was added successfully, the button label changed to Remove, and the cart item count increased. | Passed | |
| TC-PRODUCTS-008 | The selected product should be removed from the shopping cart, the button label should change to Add to cart, and the cart item count should decrease accordingly. | The product was removed successfully, the button label changed to Add to cart, and the cart item count decreased. | Passed | |


## 6. Summary

A total of 8 test cases were executed for the Products / Inventory module.

- Total Test Cases: 8
- Executed: 8
- Passed: 8
- Failed: 0
- Blocked: 0
- Pass Rate: 100%

All executed test cases passed successfully, and the actual results matched the expected results.
