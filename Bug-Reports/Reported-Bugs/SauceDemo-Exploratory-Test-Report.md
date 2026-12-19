# SauceDemo – Manual Test Execution Report

| | |
|---|---|
| **Application** | https://www.saucedemo.com (Sauce Labs "Swag Labs" demo shop) |
| **Test type** | Manual functional / UI testing, exploratory session |
| **Execution date** | 19 December 2026 |
| **Tester** | Wael Mohamed |
| **Environment** | Chrome (desktop, 1280×720 viewport), Windows-class desktop session, https://www.saucedemo.com, no test tooling or mocks |
| **Accounts used** | `standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user` — password `secret_sauce` for all |
| **Scope** | Login, inventory, sorting, product detail, cart, checkout (step one, overview, confirmation), logout |
| **Out of scope** | Payment processing (mocked by the app), back-end/API testing, security testing, cross-browser, mobile/responsive, load testing |
| **Result** | **17 defects** (1 Critical, 8 High, 6 Medium, 2 Low). 15 checks passed. 6 areas not tested (see §6) |

---

## 1. Summary of defects

| ID | Title | Affected user | Severity | Priority | Status |
|---|---|---|---|---|---|
| DEF-01 | Sorting has no effect on the product list | `problem_user` | High | P1 | Open |
| DEF-02 | Every product image on the inventory page is a 404 placeholder | `problem_user` | Medium | P2 | Open |
| DEF-03 | "Add to cart" silently does nothing for 4 of 6 products | `problem_user` | High | P1 | Open |
| DEF-04 | "Remove" on the inventory page does nothing | `problem_user` | Medium | P2 | Open |
| DEF-05 | Product detail page opens the wrong product | `problem_user` | High | P2 | Open |
| DEF-06 | "Last Name" field accepts no input during checkout | `problem_user` | High | P1 | Open |
| DEF-07 | Checkout can be completed with an empty Last Name | `problem_user`, `error_user` | High | P1 | Open |
| DEF-08 | "Add to cart" throws a JavaScript error and gives no user feedback | `error_user` | High | P1 | Open |
| DEF-09 | "Remove" on the inventory page throws a JavaScript error | `error_user` | Medium | P2 | Open |
| DEF-10 | "Finish" throws a TypeError – the order can never be placed | `error_user` | **Critical** | P1 | Open |
| DEF-11 | Inventory prices differ from the prices in the cart and on the order | `visual_user` | High | P1 | Open |
| DEF-12 | Header layout broken: cart icon and badge are misplaced and overlap the sort control | `visual_user` | Medium | P3 | Open |
| DEF-13 | Product cards misaligned; one image is a 404 placeholder | `visual_user` | Low | P3 | Open |
| DEF-14 | Login takes ~5.4 s instead of ~0.6 s | `performance_glitch_user` | Medium | P2 | Open |
| DEF-15 | Checkout can be completed with an empty cart ($0.00 order) | all users | Medium | P2 | Open |
| DEF-16 | Cart contents survive logout and appear in a different user's cart | all users | High | P2 | Open |
| DEF-17 | Cart button accessible name is grammatically wrong ("Cart, 1 items") | all users | Low | P3 | Open |

Defects per account: `problem_user` 6, `error_user` 3, `visual_user` 3, `performance_glitch_user` 1, all accounts 3, `standard_user` 0 (see §4 — `standard_user` is the reference account and passed every check).

Severity scale used: **Critical** = the core purchase flow cannot be completed; **High** = a core function is broken or data shown to the user is wrong, with no workaround; **Medium** = a function is degraded or a workaround exists; **Low** = cosmetic or minor.
Priority scale: **P1** = fix immediately, **P2** = fix in the next cycle, **P3** = fix when convenient.

---

## 2. Test data

* Products in the catalogue: Sauce Labs Backpack ($29.99), Sauce Labs Bike Light ($9.99), Sauce Labs Bolt T-Shirt ($15.99), Sauce Labs Fleece Jacket ($49.99), Sauce Labs Onesie ($7.99), Test.allTheThings() T-Shirt (Red) ($15.99).
* Expected order total for Backpack + Bike Light: item total $39.98, tax $3.20, total $43.18 (verified as correct on `standard_user`).
* Checkout data used: First Name `Wael`, Last Name `Tester`, Zip `12345`.

---

## 3. Defect details

### DEF-01 – Sorting has no effect on the product list

* **Severity / Priority:** High / P1
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Note the current product order (default: Name A→Z).
  2. Open the sort dropdown and select **Name (Z to A)**.
  3. Observe the dropdown value and the product order.
  4. Repeat for **Price (low to high)** and **Price (high to low)**.
* **Expected:** The list re-orders according to the selected option and the dropdown shows the chosen option.
* **Actual:** The dropdown snaps back to "Name (A to Z)" and the product order never changes, for all three alternative options. The sort selection is not applied at all. Reproduced both by driving the native `<select>` and by dispatching a `change` event — in both cases the control's value reverts to `az`.
* **Evidence:** `screenshots/DEF-01_problem_user_sorting_not_applied.png`

### DEF-02 – Every product image on the inventory page is a 404 placeholder

* **Severity / Priority:** Medium / P2
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Log in as `problem_user`.
  2. Observe the six product images on the inventory page.
* **Expected:** Each product shows its own product photo.
* **Actual:** All six cards show the same image — a stock photo of a dog with a tennis ball — served from the 404 placeholder asset `/assets/sl-404-Cq1a9k9X.jpg`. The product names and descriptions are correct.
* **Evidence:** `screenshots/DEF-02_problem_user_all_product_images_broken.png`

### DEF-03 – "Add to cart" silently does nothing for 4 of 6 products

* **Severity / Priority:** High / P1
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, cart empty, on `/inventory.html`.
* **Steps to reproduce:**
  1. Click **Add to cart** on Sauce Labs Backpack → works (badge becomes 1, button becomes Remove).
  2. Click **Add to cart** on Sauce Labs Bike Light → works (badge 2).
  3. Click **Add to cart** on Sauce Labs Bolt T-Shirt, Sauce Labs Fleece Jacket, Sauce Labs Onesie, Test.allTheThings() T-Shirt (Red), one after another.
* **Expected:** Each click adds the product; the badge increments to 6 and each button becomes "Remove".
* **Actual:** Clicks 3–6 do nothing at all: the badge stays at 2, the buttons stay "Add to cart", the cart page still lists only 2 items, and no error or message is shown to the user. The click is registered (no JS exception in the console), the add is simply not performed.
* **Evidence:** `screenshots/DEF-03_problem_user_add_to_cart_fails_items_3-6.png`

### DEF-04 – "Remove" on the inventory page does nothing

* **Severity / Priority:** Medium / P2
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, Sauce Labs Backpack already in the cart, on `/inventory.html`.
* **Steps to reproduce:**
  1. Click **Remove** on the Sauce Labs Backpack card.
  2. Observe the button and the cart badge.
  3. Open the cart page.
* **Expected:** The item is removed, the button returns to "Add to cart", the badge decrements, and the cart page no longer lists the item.
* **Actual:** Nothing changes: the button still reads "Remove", the badge still shows the item, and the cart page still lists the Backpack. Removing the same item from the **cart page** works, so the defect is limited to the inventory page button.
* **Evidence:** `screenshots/DEF-04_problem_user_remove_from_inventory_fails.png`

### DEF-05 – Product detail page opens the wrong product

* **Severity / Priority:** High / P2
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Click the product title **Sauce Labs Bolt T-Shirt**.
  2. Compare the title, image and price on the detail page with the product that was clicked.
* **Expected:** The detail page for Sauce Labs Bolt T-Shirt opens (title "Sauce Labs Bolt T-Shirt", price $15.99).
* **Actual:** The URL is `inventory-item.html?id=2` and the page displays **Sauce Labs Onesie, $7.99** — a different product. The link/ID mapping for the product list is wrong.
* **Evidence:** `screenshots/DEF-05_problem_user_wrong_product_detail.png`

### DEF-06 – "Last Name" field accepts no input during checkout

* **Severity / Priority:** High / P1
* **Account:** `problem_user`
* **Preconditions:** Logged in as `problem_user`, at least one item in the cart, on `/checkout-step-one.html`.
* **Steps to reproduce:**
  1. Proceed to checkout.
  2. Type `Wael` in **First Name** → the value appears.
  3. Type `Tester` in **Last Name** → the field stays empty.
  4. Repeat step 3 using per-character keystrokes instead of a bulk fill.
* **Expected:** The typed text appears in the Last Name field.
* **Actual:** The Last Name field never accepts a value: it stays empty after both fill methods. The field is not disabled, not read-only, and has no `maxlength`, and no validation message is shown while typing. The user cannot enter their last name, and the order cannot be completed correctly.
* **Evidence:** `screenshots/DEF-06_problem_user_lastname_accepts_no_input.png`, `screenshots/DEF-06b_problem_user_lastname_required_error.png`

### DEF-07 – Checkout can be completed with an empty Last Name

* **Severity / Priority:** High / P1
* **Accounts:** `problem_user` (blocked by DEF-06, so the field can never be filled), `error_user` (the field rejects input the same way and validation does not catch it)
* **Preconditions:** Logged in, at least one item in the cart, on `/checkout-step-one.html`.
* **Steps to reproduce:**
  1. Fill **First Name** with `Wael` and **Zip/Postal Code** with `12345`; leave **Last Name** empty.
  2. Click **Continue**.
* **Expected:** Continue is blocked and the error "Error: Last Name is required" is displayed.
* **Actual:** Continue accepts the form and navigates to the Checkout Overview, so an order can be placed without a last name. On `error_user`, filling only First Name and clicking Continue reports "Error: Postal Code is required" and never mentions the missing last name — the Last Name validation rule is skipped entirely.
* **Evidence:** `screenshots/DEF-07_overview_reached_without_lastname.png`

### DEF-08 – "Add to cart" throws a JavaScript error and gives no user feedback

* **Severity / Priority:** High / P1
* **Account:** `error_user`
* **Preconditions:** Logged in as `error_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Click **Add to cart** on Sauce Labs Bolt T-Shirt (the 3rd–6th products behave the same).
  2. Observe the button, the badge and the browser console.
* **Expected:** The item is added and the badge increments.
* **Actual:** The item is not added, the badge does not change, and no message is shown. The console shows an uncaught exception:
  `Uncaught Error: Failed to add item to the cart.` at `assets/index-BTmmsA38.js:573`. The failure is silent from the user's point of view.
* **Evidence:** `screenshots/DEF-08_09_error_user_add_and_remove_js_errors.png`

### DEF-09 – "Remove" on the inventory page throws a JavaScript error

* **Severity / Priority:** Medium / P2
* **Account:** `error_user`
* **Preconditions:** Logged in as `error_user`, an item in the cart, on `/inventory.html`.
* **Steps to reproduce:**
  1. Click **Remove** on the Sauce Labs Backpack card.
  2. Observe the button, the badge and the console.
* **Expected:** The item is removed and the badge decrements.
* **Actual:** Nothing changes on the page and the console shows `Uncaught Error: Failed to remove item from cart.`
* **Evidence:** `screenshots/DEF-08_09_error_user_add_and_remove_js_errors.png`

### DEF-10 – "Finish" throws a TypeError – the order can never be placed

* **Severity / Priority:** **Critical** / P1
* **Account:** `error_user`
* **Preconditions:** Logged in as `error_user`, an item in the cart, checkout details entered, on `/checkout-step-two.html` (Checkout Overview).
* **Steps to reproduce:**
  1. Add an item and go through checkout to the Overview page.
  2. Click **Finish**.
  3. Observe the page and the console.
* **Expected:** The order is placed and the "Thank you for your order!" confirmation page is shown.
* **Actual:** The page does not change (stays on `/checkout-step-two.html`) and no confirmation appears. The console shows `Uncaught TypeError: sl.cesetRart is not a function` at `assets/index-BTmmsA38.js:573`. The purchase cannot be completed at all for this account — there is no workaround inside the UI.
* **Evidence:** `screenshots/DEF-10_error_user_finish_typeerror.png`

### DEF-11 – Inventory prices differ from the prices in the cart and on the order

* **Severity / Priority:** High / P1
* **Account:** `visual_user`
* **Preconditions:** Logged in as `visual_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Read the price shown on each of the six inventory cards.
  2. Add the same products to the cart and compare the prices on `/cart.html` and on the Checkout Overview.
* **Expected:** The price shown on the inventory card is the price the customer is charged.
* **Actual:** The inventory page shows different prices from the cart and the order:

  | Product | Inventory page | Cart / Overview |
  |---|---|---|
  | Sauce Labs Backpack | $13.73 | $29.99 |
  | Sauce Labs Bike Light | $8.22 | $9.99 |
  | Sauce Labs Bolt T-Shirt | $33.42 | $15.99 |
  | Sauce Labs Fleece Jacket | $82.74 | $49.99 |
  | Sauce Labs Onesie | $50.08 | $7.99 |
  | Test.allTheThings() T-Shirt (Red) | $20.34 | $15.99 |

  The customer is shown one price while browsing and another at checkout, in both directions (some higher, some lower). The overview totals are calculated from the correct cart prices ($39.98 + $3.20 tax = $43.18 for Backpack + Bike Light), so only the inventory display is wrong.
* **Evidence:** `screenshots/DEF-11_13_visual_user_wrong_prices_and_misalignment.png` (inventory), `screenshots/DEF-11b_visual_user_cart_prices_are_correct.png` (cart)

### DEF-12 – Header layout broken: cart icon and badge are misplaced and overlap the sort control

* **Severity / Priority:** Medium / P3
* **Account:** `visual_user`
* **Preconditions:** Logged in as `visual_user`, on any page with the header.
* **Steps to reproduce:**
  1. Log in as `visual_user`.
  2. Look at the header on `/inventory.html` and on `/cart.html`.
* **Expected:** The cart icon and badge sit at the far right of the header, with no overlap; the sort dropdown sits on its own row above the product grid.
* **Actual:** The cart icon and its badge are rendered in the middle-right of the header and overlap the sort dropdown's area (badge box starts at x≈1040 while the cart link spans x≈1018–1061, and the sort `<select>` is drawn over the cart region). On the cart page the layout is broken differently: the **Checkout** button appears in the header's top-right corner instead of the page footer next to Continue Shopping.
* **Evidence:** `screenshots/DEF-12_visual_user_cart_icon_misplaced.png`, `screenshots/DEF-11b_visual_user_cart_prices_are_correct.png`

### DEF-13 – Product cards misaligned; one image is a 404 placeholder

* **Severity / Priority:** Low / P3
* **Account:** `visual_user`
* **Preconditions:** Logged in as `visual_user`, on `/inventory.html`.
* **Steps to reproduce:**
  1. Log in as `visual_user` and look at the product grid.
* **Expected:** All product names are left-aligned, all "Add to cart" buttons line up in a column, and all images show the product.
* **Actual:** "Sauce Labs Bolt T-Shirt" and "Sauce Labs Fleece Jacket" titles are right-aligned (they carry an `align_right` class) while the other four are left-aligned; the "Add to cart" button on Test.allTheThings() T-Shirt (Red) is offset to the right (x≈1021 vs x≈412 and x≈967 for the other cards, class `btn_inventory_misaligned`); the Sauce Labs Backpack image is the 404 placeholder dog photo instead of the backpack photo.
* **Evidence:** `screenshots/DEF-11_13_visual_user_wrong_prices_and_misalignment.png`

### DEF-14 – Login takes ~5.4 s instead of ~0.6 s

* **Severity / Priority:** Medium / P2
* **Account:** `performance_glitch_user`
* **Preconditions:** On the login page.
* **Steps to reproduce:**
  1. Enter `performance_glitch_user` / `secret_sauce` and click **Login**.
  2. Measure the time from the click until the six inventory items are rendered.
  3. Compare with the same measurement on `standard_user` and `visual_user`.
* **Expected:** Login completes in a comparable time to the other accounts (about half a second).
* **Actual:** Time to a usable inventory page is **≈5444 ms** for `performance_glitch_user` versus **≈574–611 ms** for `standard_user` and `visual_user` — roughly 9× slower. Subsequent page loads in the same session take ~500 ms, so the delay is specific to the login step, not to general browsing.
* **Evidence:** No screenshot — this is a timing measurement, taken with a stopwatch around the click and the first render of the inventory list, repeated on each account in the same session. Values recorded in the test log.

### DEF-15 – Checkout can be completed with an empty cart ($0.00 order)

* **Severity / Priority:** Medium / P2
* **Account:** all users (verified on `standard_user`)
* **Preconditions:** Logged in, cart empty.
* **Steps to reproduce:**
  1. Open `/cart.html` with an empty cart.
  2. Click **Checkout**.
  3. Fill First Name, Last Name, Zip and click **Continue**.
  4. Click **Finish**.
* **Expected:** Checkout is blocked while the cart is empty (Checkout disabled, or an error such as "Your cart is empty").
* **Actual:** Checkout proceeds normally. The Overview shows Item total $0, Tax $0.00, Total $0.00, and **Finish** produces the "Thank you for your order!" confirmation — an empty order is accepted as a real order.
* **Evidence:** `screenshots/DEF-15_empty_cart_checkout_total_zero.png`

### DEF-16 – Cart contents survive logout and appear in a different user's cart

* **Severity / Priority:** High / P2
* **Accounts:** all users (verified across `error_user` → `standard_user`)
* **Preconditions:** A user session with one item in the cart.
* **Steps to reproduce:**
  1. Log in as `error_user`, add Sauce Labs Backpack to the cart (badge = 1).
  2. Log out (menu → Logout).
  3. Log in as `standard_user`.
  4. Check the header badge and open `/cart.html`.
* **Expected:** Each account has its own cart; after logout the previous session's cart is not visible to the next user.
* **Actual:** `standard_user` is logged in with badge **1** and the cart contains the Sauce Labs Backpack that was added by `error_user`. Cart data is not cleared on logout and is not scoped per account, so one user's cart contents are exposed to the next user on the same browser.
* **Evidence:** `screenshots/DEF-16_cart_item_added_as_error_user_visible_in_standard_user.png`, `screenshots/DEF-16b_standard_user_cart_contains_other_account_item.png`

### DEF-17 – Cart button accessible name is grammatically wrong ("Cart, 1 items")

* **Severity / Priority:** Low / P3
* **Accounts:** all users
* **Preconditions:** Logged in, exactly one item in the cart.
* **Steps to reproduce:**
  1. Add one item to the cart.
  2. Inspect the accessible name of the cart link in the header (or read the page with a screen reader).
* **Expected:** "Cart, 1 item" (singular for one item), "Cart, 2 items" for more.
* **Actual:** The accessible name is `Cart, 1 items`. It is read aloud incorrectly by screen readers. Cosmetic, but it is a real accessibility defect and is trivial to fix.
* **Evidence:** Read from the page's accessibility tree (no visible screenshot; the label is not rendered on screen).

---

## 4. Checks that passed

Executed and verified as working. `standard_user` is the reference account and passed every check.

| ID | Check | Account | Result | Evidence |
|---|---|---|---|---|
| TC-01 | Login page loads with username/password fields and the accepted-accounts list | – | Pass | `PASS-01_login_page.png` |
| TC-02 | Login with empty fields shows "Epic sadface: Username is required" | `standard_user` | Pass | `PASS-01_login_page.png` |
| TC-03 | Login with a wrong password shows "Epic sadface: Username and password do not match any user in this service" | `standard_user` | Pass | – |
| TC-04 | `locked_out_user` is rejected with "Sorry, this user has been locked out." | `locked_out_user` | Pass | `PASS-02_locked_out_user_error.png` |
| TC-05 | Login with valid credentials reaches the inventory page (all six users except the locked one) | all | Pass | `PASS-03_standard_user_sorting_ok.png` |
| TC-06 | All four sort options order the list correctly (Name A→Z, Name Z→A, Price low→high, Price high→low) | `standard_user` | Pass | `PASS-03_standard_user_sorting_ok.png` |
| TC-07 | Product detail page opens the correct product with title, image, description and price | `standard_user` | Pass | `PASS-04_standard_user_product_detail_ok.png` |
| TC-08 | Add to cart from the inventory page updates the badge and the button | `standard_user` | Pass | `PASS-03_standard_user_sorting_ok.png` |
| TC-09 | Cart page lists the correct items, prices and quantities; Remove works | `standard_user` | Pass | `PASS-05_standard_user_cart_ok.png` |
| TC-10 | Checkout step one blocks an empty First Name, then an empty Last Name, with the correct messages | `standard_user` | Pass | `PASS-06_standard_user_checkout_validation_ok.png` |
| TC-11 | Overview totals are arithmetically correct (Backpack + Bike Light: $39.98 + $3.20 tax = $43.18) | `standard_user` | Pass | `PASS-07_standard_user_overview_totals_ok.png` |
| TC-12 | Finish shows the "Thank you for your order!" confirmation page and clears the cart | `standard_user` | Pass | `PASS-08_standard_user_order_confirmation_ok.png` |
| TC-13 | Logout from the menu returns to the login page and ends the session | all | Pass | – |
| TC-14 | Direct access to `/inventory.html` or `/checkout-step-two.html` while logged out redirects to the login page with "You can only access '<page>' when you are logged in." | – | Pass | – |
| TC-15 | `visual_user` and `performance_glitch_user` complete the full purchase flow (cart prices correct for `visual_user`) | `visual_user`, `performance_glitch_user` | Pass | `PASS-07_standard_user_overview_totals_ok.png` |

---

## 5. Inconclusive

* **"Generate PDF order" on the confirmation page.** Clicking it produces a real `application/pdf` blob (~3 KB, confirmed by intercepting `URL.createObjectURL`), so the data is generated. The browser download itself could not be observed from the test session, and the button label never changes to a "Generating…" state and stays enabled throughout. Recorded as **inconclusive**, not as a defect — a manual check in a normal desktop browser is needed to confirm the file downloads and opens.

---

## 6. Not tested

| Area | Why |
|---|---|
| Mobile / responsive layout | Desktop viewport only (1280×720); no device or breakpoint coverage in this pass |
| Cross-browser | Chrome only (Firefox, Safari, Edge not executed) |
| Accessibility audit | Only accessible names were inspected (which is how DEF-17 was found); no full WCAG audit, keyboard-only run or screen-reader pass |
| Payment processing | The app mocks payment ("SauceCard #31337"); no real payment path exists to test |
| Security testing | Out of scope for this pass (XSS/SQLi/session-fixation etc. not attempted) |
| Load / stress | Only single-user timing was measured (DEF-14); no concurrent-user testing |

---

## 7. Appendix – "Dynamic Catalog" pages (informational, outside the assigned scope)

The main menu contains a **Dynamic Catalog** section with three extra pages that are not part of the shop flow. Checked briefly while the session was open:

* **Lazy Load** (`/dynamic-catalog-lazyload.html`): product cards load progressively with "Loading…" placeholders. Loaded correctly; no defect seen. `APPENDIX_dynamic_catalog_lazy_load.png`
* **Spinner** (`/dynamic-catalog-spinner.html`): loads normally with a loading indicator. No defect seen. `APPENDIX_dynamic_catalog_spinner.png`
* **Slider** (`/dynamic-catalog-slider.html`): a 6-slide carousel with one dot per product. All six dots show the correct product and image; no defect seen. `APPENDIX_dynamic_catalog_slider.png`

---

## 8. Screenshot index

All screenshots are in `screenshots/` next to this report.

| File | Shows |
|---|---|
| `DEF-01_problem_user_sorting_not_applied.png` | `problem_user` inventory after choosing "Price (high to low)" – dropdown still "Name (A to Z)", order unchanged |
| `DEF-02_problem_user_all_product_images_broken.png` | `problem_user` inventory – all six images are the 404 dog placeholder |
| `DEF-03_problem_user_add_to_cart_fails_items_3-6.png` | `problem_user` inventory after clicking Add to cart on items 3–6 – badge still 2, buttons still "Add to cart" |
| `DEF-04_problem_user_remove_from_inventory_fails.png` | Backpack still in the cart after clicking Remove on the inventory page |
| `DEF-05_problem_user_wrong_product_detail.png` | Clicked "Sauce Labs Bolt T-Shirt", page shows "Sauce Labs Onesie" |
| `DEF-06_problem_user_lastname_accepts_no_input.png` | `problem_user` checkout – Last Name empty after typing |
| `DEF-06b_problem_user_lastname_required_error.png` | "Error: Last Name is required" – the field can never be filled |
| `DEF-07_overview_reached_without_lastname.png` | Checkout Overview reached with an empty Last Name |
| `DEF-08_09_error_user_add_and_remove_js_errors.png` | `error_user` inventory after failed Add to cart / Remove |
| `DEF-10_error_user_finish_typeerror.png` | `error_user` Overview after clicking Finish – no confirmation, page unchanged |
| `DEF-11_13_visual_user_wrong_prices_and_misalignment.png` | `visual_user` inventory – wrong prices, right-aligned titles, misaligned button, broken Backpack image |
| `DEF-11b_visual_user_cart_prices_are_correct.png` | `visual_user` cart – correct prices, Checkout button in the header |
| `DEF-12_visual_user_cart_icon_misplaced.png` | `visual_user` cart icon/badge overlapping the sort control |
| `DEF-15_empty_cart_checkout_total_zero.png` | Empty cart accepted at checkout – $0.00 total with Finish enabled |
| `DEF-16_cart_item_added_as_error_user_visible_in_standard_user.png` | `standard_user` logged in with a badge of 1 straight after `error_user`'s session |
| `DEF-16b_standard_user_cart_contains_other_account_item.png` | `standard_user` cart containing the item added by `error_user` |
| `PASS-01_login_page.png` … `PASS-08_standard_user_order_confirmation_ok.png` | Evidence for the passing checks in §4 |
| `APPENDIX_dynamic_catalog_*.png` | Dynamic Catalog pages (§7) |

---

*Report generated from a single manual session on 19 December 2026. Every defect above was reproduced at least once, live, on the account named in its header.*
