# Checkout Test Cases

## 1. Introduction

This document contains detailed test cases for the Checkout module of the Swag Labs application.

The test cases are derived from the previously defined Checkout Test Scenarios and are designed to verify checkout access, customer information input, field validation, and checkout navigation.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual Testing

## 3. Preconditions

- The user has valid login credentials.
- The user is logged in successfully.
- At least one product has been added to the shopping cart.

## 4. Test Cases

### TC-CHECKOUT-001: Access Checkout from Shopping Cart

- **Test Scenario ID:** TS-CHECKOUT-001
- **Preconditions:** The user is on the Shopping Cart page and at least one product is added.

**Test Steps:**

1. Open the Shopping Cart page.
2. Click the Checkout button.
3. Observe the displayed page.

**Expected Result:**

The application should navigate to the Checkout Information page.

---

### TC-CHECKOUT-002: Enter First Name on Checkout Page

- **Test Scenario ID:** TS-CHECKOUT-002
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- First Name: John

**Test Steps:**

1. Enter a first name in the First Name field.
2. Observe the entered value.

**Expected Result:**

The First Name field should accept and display the entered value.

---

### TC-CHECKOUT-003: Enter Last Name on Checkout Page

- **Test Scenario ID:** TS-CHECKOUT-003
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- Last Name: Doe

**Test Steps:**

1. Enter a last name in the Last Name field.
2. Observe the entered value.

**Expected Result:**

The Last Name field should accept and display the entered value.

---

### TC-CHECKOUT-004: Enter Postal Code on Checkout Page

- **Test Scenario ID:** TS-CHECKOUT-004
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- Postal Code: 12345

**Test Steps:**

1. Enter a postal code in the Postal Code field.
2. Observe the entered value.

**Expected Result:**

The Postal Code field should accept and display the entered value.

---

### TC-CHECKOUT-005: Proceed with Empty First Name

- **Test Scenario ID:** TS-CHECKOUT-005
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- First Name: Empty
- Last Name: Doe
- Postal Code: 12345

**Test Steps:**

1. Leave the First Name field empty.
2. Enter a valid last name.
3. Enter a valid postal code.
4. Click the Continue button.

**Expected Result:**

The application should prevent the user from proceeding and display a validation message indicating that the First Name field is required.

---

### TC-CHECKOUT-006: Proceed with Empty Last Name

- **Test Scenario ID:** TS-CHECKOUT-006
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- First Name: John
- Last Name: Empty
- Postal Code: 12345

**Test Steps:**

1. Enter a valid first name.
2. Leave the Last Name field empty.
3. Enter a valid postal code.
4. Click the Continue button.

**Expected Result:**

The application should prevent the user from proceeding and display a validation message indicating that the Last Name field is required.

---

### TC-CHECKOUT-007: Proceed with Empty Postal Code

- **Test Scenario ID:** TS-CHECKOUT-007
- **Preconditions:** The Checkout Information page is displayed.

**Test Data:**
- First Name: John
- Last Name: Doe
- Postal Code: Empty

**Test Steps:**

1. Enter a valid first name.
2. Enter a valid last name.
3. Leave the Postal Code field empty.
4. Click the Continue button.

**Expected Result:**

The application should prevent the user from proceeding and display a validation message indicating that the Postal Code field is required.

---

### TC-CHECKOUT-008: Proceed with Valid Checkout Information

- **Test Scenario ID:** TS-CHECKOUT-008
- **Preconditions:** The Checkout Information page is displayed and at least one product is in the cart.

**Test Data:**
- First Name: John
- Last Name: Doe
- Postal Code: 12345

**Test Steps:**

1. Enter a valid first name.
2. Enter a valid last name.
3. Enter a valid postal code.
4. Click the Continue button.
5. Observe the displayed page.

**Expected Result:**

The application should accept the entered information and navigate to the Order Overview page.

---

### TC-CHECKOUT-009: Cancel Checkout and Return to Shopping Cart

- **Test Scenario ID:** TS-CHECKOUT-009
- **Preconditions:** The Checkout Information page is displayed.

**Test Steps:**

1. Click the Cancel button.
2. Observe the displayed page.

**Expected Result:**

The application should cancel the checkout process and return the user to the Shopping Cart page.

---


## 5. Test Execution Results

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-CHECKOUT-001 | The application should navigate to the Checkout Information page. | The application successfully navigated to the Checkout Information page from the shopping cart. | Passed | |
| TC-CHECKOUT-002 | The First Name field should accept and display the entered value. | The First Name field accepted and displayed the entered value successfully. | Passed | |
| TC-CHECKOUT-003 | The Last Name field should accept and display the entered value. | The Last Name field accepted and displayed the entered value successfully using standard_user. | Passed | |
| TC-CHECKOUT-004 | The Postal Code field should accept and display the entered value. | The Postal Code field accepted and displayed the entered value successfully. | Passed | |
| TC-CHECKOUT-005 | The application should prevent the user from proceeding and display a validation message indicating that the First Name field is required. | The application prevented progression and displayed the expected First Name validation message. | Passed | |
| TC-CHECKOUT-006 | The application should prevent the user from proceeding and display a validation message indicating that the Last Name field is required. | The application prevented progression and displayed the expected Last Name validation message using standard_user. | Passed | |
| TC-CHECKOUT-007 | The application should prevent the user from proceeding and display a validation message indicating that the Postal Code field is required. | Not Executed | Not Executed | Pending verification. |
| TC-CHECKOUT-008 | The application should accept the entered information and navigate to the Order Overview page. | The application accepted the checkout information and successfully navigated to the Order Overview page. | Passed | |
| TC-CHECKOUT-009 | The application should cancel the checkout process and return the user to the Shopping Cart page. | Not Executed | Not Executed | Pending verification. |



## 6. Summary

A total of 9 test cases have been defined for the Checkout module.

- Total Test Cases: 9
- Executed: 7
- Passed: 7
- Failed: 0
- Blocked: 0
- Not Executed: 2
- Pass Rate (Executed Test Cases): 100%

All 7 executed test cases passed successfully, and the actual results matched the expected results.

Two test cases remain pending execution.
