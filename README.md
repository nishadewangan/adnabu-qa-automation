# AdNabu QA Automation

## Tech Stack
- Java 17 + Selenium 4.21
- TestNG 7.10
- WebDriverManager
- Page Object Model

## Project Structure
src/main/java/adnabu/
├── utils/Config.java
├── utils/DriverManager.java
├── pages/PasswordPage.java
├── pages/SearchPage.java
├── pages/ProductPage.java
└── tests/SearchAndAddToCartTest.java

## Setup & Run
1. Install Java 17+
2. Install Maven
3. Clone this repo
4. Run: `mvn test`

## Test Scenario
Search for a product and add it to cart successfully

## Test Results
All 3 tests PASSED ✅
- testUnlockStore
- testSearchReturnsResults  
- testAddFirstResultToCart

Total execution time: 13 seconds
