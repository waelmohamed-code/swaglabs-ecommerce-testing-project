# Logout Test Cases

## 1. Introduction

This document contains detailed test cases for the Logout module of the Swag Labs application.

The test cases are derived from the previously defined Logout Test Scenarios and are designed to verify logout availability, successful logout, redirection to the Login page, session termination, and access restrictions after logout.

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

### TC-LOGOUT-001: Verify Logout Option in Application Menu

- **Test Scenario ID:** TS-LOGOUT-001
- **Preconditions:** The user is logged in and the Products page is displayed.

**Test Steps:**

1. Click the menu button.
2. Observe the displayed menu.
3. Locate the Logout option.

**Expected Result:**

The Logout option should be visible and available in the application menu.

---

### TC-LOGOUT-002: Verify Successful Logout

- **Test Scenario ID:** TS-LOGOUT-002
- **Preconditions:** The user is logged in successfully.

**Test Steps:**

1. Open the application menu.
2. Click the Logout option.
3. Observe the displayed page.

**Expected Result:**

The application should successfully log out the user.

---

### TC-LOGOUT-003: Verify Redirection to Login Page After Logout

- **Test Scenario ID:** TS-LOGOUT-003
- **Preconditions:** The user is logged in successfully.

**Test Steps:**

1. Open the application menu.
2. Click the Logout option.
3. Observe the displayed page.

**Expected Result:**

The application should redirect the user to the Login page after logout.

---

### TC-LOGOUT-004: Verify User Session Termination After Logout

- **Test Scenario ID:** TS-LOGOUT-004
- **Preconditions:** The user is logged in successfully.

**Test Steps:**

1. Open the application menu.
2. Click the Logout option.
3. Verify that the Login page is displayed.
4. Attempt to access the Products page directly using its URL.

**Expected Result:**

The user's authenticated session should be terminated, and the application should require the user to log in again before accessing protected pages.

---

### TC-LOGOUT-005: Verify Access Restriction to Protected Pages After Logout

- **Test Scenario ID:** TS-LOGOUT-005
- **Preconditions:** The user has logged out successfully.

**Test Steps:**

1. Attempt to access the Products page directly using its URL.
2. Observe the application's response.
3. If possible, use the browser's Back button to attempt to return to a previously accessed protected page.

**Expected Result:**

The application should prevent access to protected pages after logout and redirect the user to the Login page or require authentication.

---

## 5. Test Execution Results

Test execution results will be recorded after executing the test cases against the application.

| Test Case ID | Actual Result | Status | Comments |
|---|---|---|---|
| TC-LOGOUT-001 | Not Executed | Not Run | |
| TC-LOGOUT-002 | Not Executed | Not Run | |
| TC-LOGOUT-003 | Not Executed | Not Run | |
| TC-LOGOUT-004 | Not Executed | Not Run | |
| TC-LOGOUT-005 | Not Executed | Not Run | |

## 6. Summary

A total of 5 test cases have been defined for the Logout module.

These test cases cover logout availability, successful logout, redirection to the Login page, session termination, and access restrictions after logout.

Test execution will be performed in a later phase.
