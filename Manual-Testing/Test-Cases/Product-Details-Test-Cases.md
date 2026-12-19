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

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-PRODUCT-DETAILS-001 | The application should navigate to the Product Details page of the selected product. | The application successfully navigated to the Product Details page after clicking the product name. | Passed | |
| TC-PRODUCT-DETAILS-002 | The application should navigate to the Product Details page of the selected product. | The application successfully navigated to the Product Details page after clicking the product image. | Passed | |
| TC-PRODUCT-DETAILS-003 | The Product Details page should display the selected product's name, description, image, and price. | The Product Details page displayed the selected product's name, description, image, and price correctly. | Passed | |
| TC-PRODUCT-DETAILS-004 | The product information displayed on the Product Details page should match the selected product's information on the Products page. | The product information on the Product Details page matched the information displayed on the Products page. | Passed | |
| TC-PRODUCT-DETAILS-005 | The selected product should be added to the shopping cart, the button label should change to Remove, and the cart item count should increase accordingly. | The product was successfully added to the cart, the button label changed to Remove, and the cart item count increased. | Passed | |
| TC-PRODUCT-DETAILS-006 | The selected product should be removed from the shopping cart, the button label should change to Add to cart, and the cart item count should decrease accordingly. | The product was successfully removed from the cart, the button label changed to Add to cart, and the cart item count decreased. | Passed | |
| TC-PRODUCT-DETAILS-007 | The application should navigate back to the Products page. | The application successfully returned to the Products page after clicking the Back to products button. | Passed | |



## 6. Summary

A total of 7 test cases were executed for the Product Details module.

- Total Test Cases: 7
- Executed: 7
- Passed: 7
- Failed: 0
- Blocked: 0
- Pass Rate: 100%

All executed test cases passed successfully, and the actual results matched the expected results.

No defects were identified during the executed test cases.
