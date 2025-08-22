# XTRA BOOK E2E Automation Testing Project
This project automates the end-to-end testing of the [XTRA BOOK](https://xtratheme.com/elementor/book-shop/) web application using Selenium WebDriver, TestNG, and Java. It covers functional test scenarios such as login, product selection, cart validation, and checkout process.

-----
## Project Structure
```
xtra-book-e2e-automation/
├── pom.xml
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── xtratheme
│   │               └── book
│   │                   ├── pages
│   │                   │   ├── HomePage.java
│   │                   │   ├── ProductPage.java
│   │                   │   └── CartPage.java
│   │                   └── utils
│   │                       └── WebDriverManager.java
│   └── test
│       └── java
│           └── com
│               └── xtratheme
│                   └── book
│                       ├── tests
│                       │   ├── HomePageTest.java
│                       │   ├── ProductPageTest.java
│                       │   └── CartPageTest.java
│                       └── listeners
│                           └── TestListener.java
└── resources
    └── allure-results
```
-------
### ✅ Features Covered

- 🔐 Login Functionality (valid and invalid credentials)
- 🛒 Adding/Removing Products to/from Cart
- 🧾 Checkout Process
- 📦 Order Confirmation
- ❌ Negative Testing Scenarios
- ✔- ️ Assertions & Validations

-------
#### Tech Stack

- Java 11+
- Selenium WebDriver
- TestNG
- Maven (for dependency management)
- Page Object Model (POM) Design Pattern
- ExtentReports or Allure (optional for reporting)


-------
##### 🚀 Getting Started
1. Clone the repository: 
git clone https://github.com/your-username/xtratheme.com/elementor/book-shop/-automation.git
cd xtrabook-automation

Test Credentials Use the following test users provided by XTRA BOOK:

Username Password Description tomsmith Valid 
🧪 Sample Test Flow Navigate to https://xtratheme.com/elementor/book-shop/

Log in as tomsmith

Add products to the cart

Proceed to checkout

Fill in user info

Confirm the order

Assert that the order confirmation is displayed

📝 Reporting (Optional) You can integrate:

ExtentReports for visual HTML test reports.

Allure Reports for detailed test execution logs.

📷 Screenshots (Optional: Add sample screenshots of the test in action or final reports)

👩‍💻 Contributors  Khaled Ghazy  – Project Author

   







