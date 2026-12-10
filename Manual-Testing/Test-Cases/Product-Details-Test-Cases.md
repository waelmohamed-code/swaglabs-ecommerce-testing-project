# Product Details Test Cases

## 1. Introduction

This document contains detailed test cases for the Product Details module of the Swag Labs application.

The test cases are derived from the previously defined Product Details Test Scenarios and are designed to verify product details navigation, information display, and shopping cart functionality.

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

### TC-PRODUCT-DETAILS-001: Open Product Details by Clicking Product Name

- **Test Scenario ID:** TS-PRODUCT-DETAILS-001
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Select an available product from the Products page.
2. Click the product name.
3. Observe the displayed page.

**Expected Result:**

The application should navigate to the Product Details page of the selected product.

---

### TC-PRODUCT-DETAILS-002: Open Product Details by Clicking Product Image

- **Test Scenario ID:** TS-PRODUCT-DETAILS-002
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Select an available product from the Products page.
2. Click the product image.
3. Observe the displayed page.

**Expected Result:**

The application should navigate to the Product Details page of the selected product.

---

### TC-PRODUCT-DETAILS-003: Verify Product Information Display

- **Test Scenario ID:** TS-PRODUCT-DETAILS-003
- **Preconditions:** The Product Details page is displayed.

**Test Steps:**

1. Open any product from the Products page.
2. Observe the product name.
3. Observe the product description.
4. Observe the product image.
5. Observe the product price.

**Expected Result:**

The Product Details page should display the selected product's name, description, image, and price.

---

### TC-PRODUCT-DETAILS-004: Verify Product Information Matches the Selected Product

- **Test Scenario ID:** TS-PRODUCT-DETAILS-004
- **Preconditions:** The Products page is displayed.

**Test Steps:**

1. Select a product from the Products page.
2. Note its name, description, and price.
3. Open its Product Details page.
4. Compare the displayed information with the information shown on the Products page.

**Expected Result:**

The product information displayed on the Product Details page should match the selected product's information on the Products page.

---

### TC-PRODUCT-DETAILS-005: Add Product to Cart from Product Details Page

- **Test Scenario ID:** TS-PRODUCT-DETAILS-005
- **Preconditions:** The Product Details page is displayed and the selected product has not been added to the cart.

**Test Steps:**

1. Open a product's details page.
2. Click the Add to cart button.
3. Observe the button label.
4. Observe the shopping cart icon.

**Expected Result:**

The selected product should be added to the shopping cart, the button label should change to Remove, and the cart item count should increase accordingly.

---

### TC-PRODUCT-DETAILS-006: Remove Product from Cart from Product Details Page

- **Test Scenario ID:** TS-PRODUCT-DETAILS-006
- **Preconditions:** The Product Details page is displayed and the selected product has already been added to the cart.

**Test Steps:**

1. Open the details page of a product that has already been added to the cart.
2. Click the Remove button.
3. Observe the button label.
4. Observe the shopping cart icon.

**Expected Result:**

The selected product should be removed from the shopping cart, the button label should change to Add to cart, and the cart item count should decrease accordingly.

---

### TC-PRODUCT-DETAILS-007: Return to Products Page from Product Details Page

- **Test Scenario ID:** TS-PRODUCT-DETAILS-007
- **Preconditions:** The Product Details page is displayed.

**Test Steps:**

1. Open any product's details page.
2. Click the Back to products button.
3. Observe the displayed page.

**Expected Result:**

The application should navigate back to the Products page.

---

## 5. Test Execution Results

Test execution results will be recorded after executing the test cases against the application.

| Test Case ID | Actual Result | Status | Comments |
|---|---|---|---|
| TC-PRODUCT-DETAILS-001 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-002 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-003 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-004 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-005 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-006 | Not Executed | Not Run | |
| TC-PRODUCT-DETAILS-007 | Not Executed | Not Run | |

## 6. Summary

A total of 7 test cases have been defined for the Product Details module.

These test cases cover navigation to the Product Details page, product information display and verification, shopping cart operations, and returning to the Products page.

Test execution will be performed in a later phase.
