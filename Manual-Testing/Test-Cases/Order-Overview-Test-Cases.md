# Order Overview Test Cases

## 1. Introduction

This document contains detailed test cases for the Order Overview module of the Swag Labs application.

The test cases are derived from the previously defined Order Overview Test Scenarios and are designed to verify selected product information, price calculations, purchase completion, and order cancellation.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual Testing

## 3. Preconditions

- The user has valid login credentials.
- The user is logged in successfully.
- At least one product has been added to the shopping cart.
- The user has entered the required checkout information.
- The Order Overview page is displayed.

## 4. Test Cases

### TC-ORDER-OVERVIEW-001: Verify Selected Products Are Displayed

- **Test Scenario ID:** TS-ORDER-OVERVIEW-001
- **Preconditions:** The Order Overview page is displayed and the cart contains one or more products.

**Test Steps:**

1. Observe the products displayed on the Order Overview page.
2. Compare them with the products selected in the shopping cart.
3. Verify that all selected products are displayed.

**Expected Result:**

All products selected for purchase should be displayed on the Order Overview page.

---

### TC-ORDER-OVERVIEW-002: Verify Product Names and Prices

- **Test Scenario ID:** TS-ORDER-OVERVIEW-002
- **Preconditions:** The Order Overview page is displayed.

**Test Steps:**

1. Observe the name of each displayed product.
2. Observe the price of each product.
3. Compare the displayed information with the selected products.

**Expected Result:**

The correct name and price should be displayed for each selected product.

---

### TC-ORDER-OVERVIEW-003: Verify Item Subtotal Calculation

- **Test Scenario ID:** TS-ORDER-OVERVIEW-003
- **Preconditions:** The Order Overview page is displayed and contains at least one product.

**Test Steps:**

1. Note the price of each selected product.
2. Calculate the sum of all selected product prices.
3. Observe the Item total displayed on the Order Overview page.
4. Compare the calculated amount with the displayed amount.

**Expected Result:**

The displayed Item total should equal the sum of the prices of all selected products.

---

### TC-ORDER-OVERVIEW-004: Verify Tax Calculation

- **Test Scenario ID:** TS-ORDER-OVERVIEW-004
- **Preconditions:** The Order Overview page is displayed and contains at least one product.

**Test Steps:**

1. Observe the Item total.
2. Observe the displayed tax amount.
3. Calculate the expected tax based on the displayed item subtotal and the application's tax calculation.
4. Compare the calculated tax with the displayed tax amount.

**Expected Result:**

The displayed tax amount should match the tax calculated by the application.

---

### TC-ORDER-OVERVIEW-005: Verify Order Total Calculation

- **Test Scenario ID:** TS-ORDER-OVERVIEW-005
- **Preconditions:** The Order Overview page is displayed.

**Test Steps:**

1. Observe the Item total.
2. Observe the displayed tax amount.
3. Calculate the expected order total by adding the Item total and tax.
4. Observe the displayed Total amount.
5. Compare the calculated total with the displayed amount.

**Expected Result:**

The displayed Total amount should equal the Item total plus the tax amount.

---

### TC-ORDER-OVERVIEW-006: Complete Purchase Using Finish Button

- **Test Scenario ID:** TS-ORDER-OVERVIEW-006
- **Preconditions:** The Order Overview page is displayed and the order details are available.

**Test Steps:**

1. Review the selected products and order summary.
2. Click the Finish button.
3. Observe the displayed page.

**Expected Result:**

The application should complete the purchase and navigate to the Order Confirmation page.

---

### TC-ORDER-OVERVIEW-007: Cancel Order and Return to Products Page

- **Test Scenario ID:** TS-ORDER-OVERVIEW-007
- **Preconditions:** The Order Overview page is displayed.

**Test Steps:**

1. Click the Cancel button.
2. Observe the displayed page.

**Expected Result:**

The application should cancel the checkout process and navigate to the Products page.

---


## 5. Test Execution Results

| Test Case ID | Actual Result | Status | Comments |
|---|---|---|---|
| TC-ORDER-OVERVIEW-001 | All selected products were displayed correctly on the Order Overview page. | Passed | |
| TC-ORDER-OVERVIEW-002 | The correct product names and prices were displayed for the selected products. | Passed | |
| TC-ORDER-OVERVIEW-003 | The Item total matched the sum of the selected product prices. For example, Backpack ($29.99) + Bike Light ($9.99) = $39.98. | Passed | |
| TC-ORDER-OVERVIEW-004 | The displayed tax amount was calculated correctly. For the $39.98 subtotal, the tax was $3.20. | Passed | |
| TC-ORDER-OVERVIEW-005 | The displayed order total was correct. For the tested products, $39.98 + $3.20 = $43.18. | Passed | |
| TC-ORDER-OVERVIEW-006 | The application successfully completed the purchase and displayed the Order Confirmation page after clicking Finish using standard_user. | Passed | |
| TC-ORDER-OVERVIEW-007 | Not Executed | Not Executed | Pending verification. |


## 6. Summary

A total of 7 test cases have been defined for the Order Overview module.

- Total Test Cases: 7
- Executed: 6
- Passed: 6
- Failed: 0
- Blocked: 0
- Not Executed: 1
- Pass Rate (Executed Test Cases): 100%

All 6 executed test cases passed successfully, and the actual results matched the expected results.

One test case remains pending execution.
