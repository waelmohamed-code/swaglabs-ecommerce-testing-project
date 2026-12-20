# Login Test Cases

## 1. Introduction

This document contains detailed test cases for the Login module of the Swag Labs application.

The test cases are derived from the previously defined Login Test Scenarios and are designed to verify the login functionality under different conditions.

## 2. Test Environment

- Application: Swag Labs
- URL: https://www.saucedemo.com/
- Browser: Google Chrome
- Test Type: Manual and Automation Testing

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



### TC-LOGIN-006: Login with Empty Username and Password

- **Test Scenario ID:** TS-LOGIN-006
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: Empty
  - Password: Empty

**Test Steps:**

1. Leave the Username field empty.
2. Leave the Password field empty.
3. Click the Login button.

**Expected Result:**

The system should prevent login and display the validation message indicating that the username is required.

---

### TC-LOGIN-007: Login with Locked Out User

- **Test Scenario ID:** TS-LOGIN-007
- **Preconditions:** The user is on the Login page.
- **Test Data:**
  - Username: locked_out_user
  - Password: secret_sauce

**Test Steps:**

1. Enter `locked_out_user` in the Username field.
2. Enter `secret_sauce` in the Password field.
3. Click the Login button.

**Expected Result:**

The system should prevent login and display the locked-out user error message.

---
## 5. Test Execution Results

| Test Case ID | Expected Result | Actual Result | Status | Comments |
|---|---|---|---|---|
| TC-LOGIN-001 | User should be redirected to the Products page. | User was successfully logged in and redirected to the Products page. | Passed | |
| TC-LOGIN-002 | Login should be rejected and an error message should be displayed. | The application rejected the invalid credentials and displayed an error message. | Passed | Error message: "Epic sadface: Username and password do not match any user in this service". |
| TC-LOGIN-003 | The expected error message should be displayed for invalid credentials. | The application displayed the expected error message. | Passed | Message matched the expected result. |
| TC-LOGIN-004 | Login should be prevented and a username validation message should be displayed. | The application displayed "Epic sadface: Username is required". | Passed | |
| TC-LOGIN-005 | Login should be prevented and a password validation message should be displayed. | The application displayed "Epic sadface: Password is required". | Passed | |


## 6. Automation Test Execution Results

The following results were obtained by executing the Login automation tests using Selenium WebDriver, Java, and TestNG.

| Test Case ID | Scenario | Actual Result | Status |
|---|---|---|---|
| TC-LOGIN-001 | Valid Login | User was successfully logged in and redirected to the Products page. | Passed |
| TC-LOGIN-002 | Invalid Password | The application displayed the expected invalid credentials error message. | Passed |
| TC-LOGIN-003 | Invalid Username | The application displayed the expected invalid credentials error message. | Passed |
| TC-LOGIN-004 | Empty Username | The application displayed "Epic sadface: Username is required". | Passed |
| TC-LOGIN-005 | Empty Password | The application displayed "Epic sadface: Password is required". | Passed |
| TC-LOGIN-006 | Empty Username and Password | The application displayed "Epic sadface: Username is required". | Passed |
| TC-LOGIN-007 | Locked Out User | The application displayed "Epic sadface: Sorry, this user has been locked out." | Passed |

**Automation Execution Summary:**

- Total Automated Test Cases: 7
- Passed: 7
- Failed: 0
- Skipped: 0
- Pass Rate: 100%
## 7. Summary

A total of 5 test cases were executed for the Login module.

- Total Test Cases: 5
- Executed: 5
- Passed: 5
- Failed: 0
- Blocked: 0
- Pass Rate: 100%

All executed test cases passed successfully, and the actual results matched the expected results.
