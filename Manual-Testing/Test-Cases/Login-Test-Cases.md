# Login Test Cases

## 1. Introduction

This document contains detailed test cases for the Login module of the Swag Labs application.

The test cases are derived from the previously defined Login Test Scenarios and are designed to verify the login functionality under different conditions.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual Testing

## 3. Test Data

| Data | Value |
|---|---|
| Valid Username | standard_user |
| Valid Password | secret_sauce |
| Invalid Username | invalid_user |
| Invalid Password | invalid_password |

## 4. Login Test Cases

### TC-LOGIN-001: Login with Valid Credentials

- **Test Scenario ID:** TS-LOGIN-001
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: standard_user
  - Password: secret_sauce

**Test Steps:**

1. Enter a valid username in the Username field.
2. Enter a valid password in the Password field.
3. Click the Login button.

**Expected Result:**

The user should be successfully logged in and redirected to the Products page.

---

### TC-LOGIN-002: Login with Invalid Credentials

- **Test Scenario ID:** TS-LOGIN-002
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: invalid_user
  - Password: invalid_password

**Test Steps:**

1. Enter an invalid username in the Username field.
2. Enter an invalid password in the Password field.
3. Click the Login button.

**Expected Result:**

The system should prevent login and display an appropriate error message.

---

### TC-LOGIN-003: Display Error Message for Invalid Login

- **Test Scenario ID:** TS-LOGIN-003
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: invalid_user
  - Password: invalid_password

**Test Steps:**

1. Enter invalid login credentials.
2. Click the Login button.
3. Observe the displayed error message.

**Expected Result:**

An appropriate error message should be displayed to inform the user that the login attempt was unsuccessful.

---

### TC-LOGIN-004: Login with Empty Username

- **Test Scenario ID:** TS-LOGIN-004
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: Empty
  - Password: secret_sauce

**Test Steps:**

1. Leave the Username field empty.
2. Enter a valid password in the Password field.
3. Click the Login button.

**Expected Result:**

The system should prevent login and display a validation message indicating that the username is required.

---

### TC-LOGIN-005: Login with Empty Password

- **Test Scenario ID:** TS-LOGIN-005
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: standard_user
  - Password: Empty

**Test Steps:**

1. Enter a valid username in the Username field.
2. Leave the Password field empty.
3. Click the Login button.

**Expected Result:**

The system should prevent login and display a validation message indicating that the password is required.

---

## 5. Test Execution Results

Test execution results will be recorded after executing the test cases against the application.

| Test Case ID | Actual Result | Status | Comments |
|---|---|---|---|
| TC-LOGIN-001 | Not Executed | Not Run | |
| TC-LOGIN-002 | Not Executed | Not Run | |
| TC-LOGIN-003 | Not Executed | Not Run | |
| TC-LOGIN-004 | Not Executed | Not Run | |
| TC-LOGIN-005 | Not Executed | Not Run | |

## 6. Summary

A total of 5 test cases have been defined for the Login module.

These test cases cover valid login, invalid credentials, and empty field validation.

Test execution will be performed in a later phase.
