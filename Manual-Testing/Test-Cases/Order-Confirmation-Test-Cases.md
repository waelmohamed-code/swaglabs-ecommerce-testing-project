# Order Confirmation Test Cases

## 1. Introduction

This document contains detailed test cases for the Order Confirmation module of the Swag Labs application.

The test cases are derived from the previously defined Order Confirmation Test Scenarios and are designed to verify order confirmation display, success messages, order completion information, navigation, and shopping cart clearance after a successful purchase.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual Testing

## 3. Preconditions

- The user has valid login credentials.
- The user is logged in successfully.
- At least one product has been added to the shopping cart.
- The user has completed the checkout information.
- The user has clicked the Finish button on the Order Overview page.
- The Order Confirmation page is displayed.

## 4. Test Cases

### TC-ORDER-CONFIRMATION-001: Verify Order Confirmation Page Display

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-001
- **Preconditions:** The purchase has been completed successfully.

**Test Steps:**

1. Complete the checkout process.
2. Click the Finish button on the Order Overview page.
3. Observe the displayed page.

**Expected Result:**

The application should navigate to the Order Confirmation page after a successful purchase.

---

### TC-ORDER-CONFIRMATION-002: Verify Order Success Message

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-002
- **Preconditions:** The Order Confirmation page is displayed.

**Test Steps:**

1. Observe the confirmation message displayed on the page.
2. Verify that the message indicates successful order completion.

**Expected Result:**

The application should display a clear success message confirming that the order has been completed.

---

### TC-ORDER-CONFIRMATION-003: Verify Order Completion Information

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-003
- **Preconditions:** The Order Confirmation page is displayed.

**Test Steps:**

1. Observe the information displayed on the Order Confirmation page.
2. Review the order completion message and any available order status information.

**Expected Result:**

The application should display the available order completion information, including the confirmation message and any order status information provided by the application.

---

### TC-ORDER-CONFIRMATION-004: Verify Back Home Button Display

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-004
- **Preconditions:** The Order Confirmation page is displayed.

**Test Steps:**

1. Observe the Order Confirmation page.
2. Locate the Back Home button.

**Expected Result:**

The Back Home button should be visible and available on the Order Confirmation page.

---

### TC-ORDER-CONFIRMATION-005: Return to Products Page Using Back Home Button

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-005
- **Preconditions:** The Order Confirmation page is displayed.

**Test Steps:**

1. Click the Back Home button.
2. Observe the displayed page.

**Expected Result:**

The application should navigate back to the Products page.

---

### TC-ORDER-CONFIRMATION-006: Verify Shopping Cart Is Cleared After Successful Purchase

- **Test Scenario ID:** TS-ORDER-CONFIRMATION-006
- **Preconditions:** A purchase has been completed successfully.

**Test Steps:**

1. Complete a purchase containing one or more products.
2. Navigate back to the Products page using the Back Home button.
3. Observe the shopping cart icon.
4. Open the Shopping Cart page.
5. Observe the cart contents.

**Expected Result:**

All purchased items should be cleared from the shopping cart after the successful purchase.

---

## 5. Test Execution Results

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-ORDER-CONFIRMATION-001 | The application should navigate to the Order Confirmation page after a successful purchase. | The application successfully navigated to the Order Confirmation page after completing the purchase. | Passed | |
| TC-ORDER-CONFIRMATION-002 | The application should display a clear success message confirming that the order has been completed. | The application displayed a success message confirming that the order was completed successfully. | Passed | |
| TC-ORDER-CONFIRMATION-003 | The application should display the available order completion information, including the confirmation message and any order status information provided by the application. | The Order Confirmation page displayed the order completion message and available confirmation information. | Passed | |
| TC-ORDER-CONFIRMATION-004 | The Back Home button should be visible and available on the Order Confirmation page. | Not Executed | Not Run | Pending verification. |
| TC-ORDER-CONFIRMATION-005 | The application should navigate back to the Products page after clicking the Back Home button. | Not Executed | Not Run | Pending verification. |
| TC-ORDER-CONFIRMATION-006 | All purchased items should be cleared from the shopping cart after the successful purchase. | All purchased items were cleared from the shopping cart after the successful purchase. | Passed | |

## 6. Summary

- Total Test Cases: 6
- Executed Test Cases: 4
- Passed: 4
- Failed: 0
- Blocked: 0
- Not Executed: 2
- Pass Rate: 100% (Executed Test Cases)

The executed test cases passed successfully. The Order Confirmation page displayed the order completion message, and the shopping cart was cleared after the purchase.

The Back Home button display and navigation tests are pending verification.
