# Application Analysis

## 1. Application Description

Swag Labs is a demo e-commerce web application provided by Sauce Labs. It simulates an online shopping experience and allows users to browse products, manage a shopping cart, and complete a checkout process.

The application provides a testing environment for exploring and evaluating common e-commerce functionalities.

## 2. Application Modules

The Swag Labs application consists of several functional modules that support the main e-commerce shopping workflow.

The following modules have been identified for analysis and testing:

## 3. Module Analysis

### M01 - Login

Responsible for user authentication and providing access to the application.

### M02 - Products / Inventory

Responsible for displaying the available products and allowing users to browse and sort the product listing.

### M03 - Product Details

Responsible for displaying detailed information about a selected product.

### M04 - Shopping Cart

Responsible for managing the products selected by the user before checkout.

### M05 - Checkout

Responsible for collecting the customer's information required to proceed with the purchase.

### M06 - Order Overview

Responsible for displaying the order details, including selected products, prices, tax, and total amount before completing the purchase.

### M07 - Order Confirmation

Responsible for displaying the confirmation message after a successful checkout process.

### M08 - Logout

Responsible for allowing the user to log out of the application.

### M01 - Login Module

**Module Description:**

The Login module allows users to access the application by entering their username and password.

**Main Functionalities:**

- Entering a username.
- Entering a password.
- Submitting login credentials.
- Validating user credentials.
- Displaying error messages for invalid or missing credentials.

**Initial Test Considerations:**

- Login with valid credentials.
- Login with an invalid username.
- Login with an invalid password.
- Login with empty username and password fields.
- Login with an empty username.
- Login with an empty password.

**Expected Behavior:**

The application should allow users with valid credentials to access the Products page and should prevent users with invalid or missing credentials from logging in.

**Analysis Status:** In Progress

### M02 - Products / Inventory Module

**Module Description:**

The Products module displays the available products and allows users to browse, sort, and select products for purchase.

**Main Functionalities:**

- Displaying the available products.
- Displaying product names, images, and prices.
- Sorting products by name and price.
- Adding products to the shopping cart.
- Removing products from the shopping cart.
- Updating the shopping cart item count.

**Initial Test Considerations:**

- Verify that the products page loads successfully.
- Verify that all available products are displayed.
- Verify that product information is displayed correctly.
- Verify sorting products by name in ascending order (A to Z).
- Verify sorting products by name in descending order (Z to A).
- Verify sorting products by price in ascending order (Low to High).
- Verify sorting products by price in descending order (High to Low).
- Verify adding a product to the shopping cart.
- Verify removing a product from the shopping cart.
- Verify that the shopping cart item count is updated correctly.

**Expected Behavior:**

The application should display the available products with their correct information, apply the selected sorting option, and correctly update the shopping cart when products are added or removed.

**Analysis Status:** In Progress

### M03 - Product Details Module

**Module Description:**

The Product Details module displays detailed information about a selected product and allows users to manage its cart status directly from the product details page.

**Main Functionalities:**

- Displaying the selected product name.
- Displaying the product description.
- Displaying the product image.
- Displaying the product price.
- Adding the selected product to the shopping cart.
- Removing the selected product from the shopping cart.
- Navigating back to the Products page.

**Initial Test Considerations:**

- Verify that clicking a product name opens its details page.
- Verify that clicking a product image opens its details page.
- Verify that the selected product name is displayed correctly.
- Verify that the product description is displayed correctly.
- Verify that the product image is displayed correctly.
- Verify that the product price is displayed correctly.
- Verify adding the selected product to the shopping cart.
- Verify removing the selected product from the shopping cart.
- Verify navigation back to the Products page.

**Expected Behavior:**

The application should display the correct details of the selected product and allow users to add or remove the product from the shopping cart. Users should also be able to return to the Products page successfully.

**Analysis Status:** In Progress


### M04 - Shopping Cart Module

**Module Description:**

The Shopping Cart module allows users to review and manage the products they have selected before proceeding to checkout.

**Main Functionalities:**

- Viewing the shopping cart.
- Displaying products added to the cart.
- Displaying product names, descriptions, and prices.
- Removing products from the cart.
- Navigating back to the Products page using the Continue Shopping option.
- Proceeding to checkout.
- Updating the cart item count.

**Initial Test Considerations:**

- Verify that the shopping cart page opens successfully.
- Verify that added products are displayed in the cart.
- Verify that product information is displayed correctly.
- Verify that the number of cart items is correct.
- Verify removing a product from the cart.
- Verify that cart contents are updated after removing a product.
- Verify the Continue Shopping functionality.
- Verify navigation to the Checkout page.
- Verify the shopping cart when it contains no products.

**Expected Behavior:**

The application should correctly display and manage the products added to the shopping cart. Users should be able to remove products, continue shopping, or proceed to checkout.

**Analysis Status:** In Progress


### M05 - Checkout Module

**Module Description:**

The Checkout module allows users to provide the required customer information to proceed with the purchase process.

**Main Functionalities:**

- Entering the customer's first name.
- Entering the customer's last name.
- Entering the ZIP/Postal Code.
- Validating required customer information fields.
- Continuing to the order overview page.
- Canceling the checkout process and returning to the shopping cart.

**Initial Test Considerations:**

- Verify that the checkout information page opens successfully.
- Verify submitting the form with valid customer information.
- Verify submitting the form with all fields empty.
- Verify submitting the form with an empty first name.
- Verify submitting the form with an empty last name.
- Verify submitting the form with an empty ZIP/Postal Code.
- Verify handling of spaces and special characters in input fields.
- Verify navigation to the Order Overview page after submitting valid information.
- Verify the Cancel functionality.

**Expected Behavior:**

The application should accept valid customer information, prevent progression when required information is missing, and allow users to continue to the order overview page or cancel the checkout process.

**Analysis Status:** In Progress


### M06 - Order Overview Module

**Module Description:**

The Order Overview module displays a summary of the selected products and the calculated order costs before the user completes the purchase.

**Main Functionalities:**

- Displaying the selected order items.
- Displaying product names and prices.
- Calculating the item subtotal.
- Calculating the applicable tax.
- Displaying the final order total.
- Completing the purchase using the Finish button.
- Canceling the checkout process.

**Initial Test Considerations:**

- Verify that all selected products are displayed correctly.
- Verify that product names and prices match the shopping cart.
- Verify that the item subtotal is calculated correctly.
- Verify that the tax amount is calculated correctly.
- Verify that the final total is calculated correctly.
- Verify that the order summary matches the selected cart items.
- Verify the Finish functionality.
- Verify the Cancel functionality.

**Expected Behavior:**

The application should display an accurate order summary, calculate the subtotal, tax, and final total correctly, and allow users to complete or cancel the checkout process.

**Analysis Status:** In Progress


### M07 - Order Confirmation Module

**Module Description:**

The Order Confirmation module displays the result of the checkout process after the user successfully completes the purchase.

**Main Functionalities:**

- Displaying the order confirmation page.
- Displaying a successful order confirmation message.
- Displaying order completion information.
- Providing a Back Home option to return to the Products page.

**Initial Test Considerations:**

- Verify that the confirmation page is displayed after clicking Finish.
- Verify that the success confirmation message is displayed correctly.
- Verify that the order completion information is displayed correctly.
- Verify that the Back Home button is available.
- Verify navigation to the Products page using the Back Home button.
- Verify the shopping cart state after successful order completion.

**Expected Behavior:**

The application should display a clear confirmation message after a successful checkout and allow users to return to the Products page.

**Analysis Status:** In Progress


### M08 - Logout Module

**Module Description:**

The Logout module allows users to terminate their current application session and return to the Login page.

**Main Functionalities:**

- Opening the application menu.
- Displaying the Logout option.
- Logging out of the application.
- Redirecting the user to the Login page.
- Ending the current user session.

**Initial Test Considerations:**

- Verify that the application menu opens successfully.
- Verify that the Logout option is displayed.
- Verify that clicking Logout redirects the user to the Login page.
- Verify that the user cannot access protected application pages after logging out.
- Verify application behavior when using the browser back button after logout.

**Expected Behavior:**

The application should successfully terminate the user's session and redirect the user to the Login page. Protected application pages should not be accessible without valid authentication.

**Analysis Status:** In Progress


## 4. Application Workflow

The main e-commerce workflow in the Swag Labs application consists of the following steps:

1. **Login:** The user enters valid credentials to access the application.
2. **Products:** The user browses the available products and selects products for purchase.
3. **Product Details (Optional):** The user can view detailed information about a selected product before adding it to the shopping cart.
4. **Shopping Cart:** The user reviews the selected products in the shopping cart.
5. **Checkout:** The user enters the required customer information.
6. **Order Overview:** The user reviews the order details, subtotal, tax, and total amount.
7. **Order Confirmation:** The application displays a confirmation message after the user completes the purchase.

**Logout Workflow:**

The user can log out of the application through the navigation menu and return to the Login page.

**Workflow Summary:**

The main workflow represents the end-to-end shopping journey, from user authentication to successful order completion.


## 5. Initial Exploratory Testing Notes

Initial exploratory testing was performed to gain familiarity with the Swag Labs application and understand its main functionalities.

The following areas were explored:

- **Login:** The login functionality was explored using a standard test account.
- **Products / Inventory:** The product listing and sorting options were explored.
- **Shopping Cart:** Adding and removing products from the shopping cart were explored.
- **Product Details:** The product details pages were explored.
- **Checkout:** The checkout workflow was explored.
- **Navigation Menu:** The sidebar menu and its available options were explored.
- **Logout:** The logout functionality was explored.
- **Reset App State:** The Reset App State option was tested. After adding a product to the cart, using this option restored the cart to its initial state.

**Important Note:**

These observations are based on preliminary exploratory testing and do not represent formal test execution results. Detailed test cases will be designed and executed in later project phases to verify the application's behavior systematically.

**Exploratory Testing Status:** Completed (Initial Exploration)


## 6. Analysis Summary

The application analysis identified the main functional modules and the primary e-commerce workflow of the Swag Labs application.

The analysis covered user authentication, product browsing, product details, shopping cart management, checkout, order overview, order confirmation, and logout.

Initial exploratory testing provided a basic understanding of the application's behavior and helped identify key areas that require further verification.

The findings from this analysis will be used as a foundation for defining functional requirements, preparing the test plan, and designing detailed test scenarios and test cases.

**Analysis Status:** Completed (Initial Analysis)

**Next Step:** Requirements Documentation
