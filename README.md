
# GreenKart Selenium Automation Project

## Project Overview

This project is created to practise web application automation testing using Java and Selenium WebDriver.

The project automates different shopping activities on the GreenKart demo website, starting from opening the website to placing an order.

## Application Under Test

Website: https://rahulshettyacademy.com/seleniumPractise/#/

## Technologies Used

- Java 17
- Selenium WebDriver 4.55.0
- Maven
- Chrome Browser
- Git and GitHub
- Visual Studio Code / GitHub Codespaces

## Project Structure

GreenKart-Selenium/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── greenkart/
│                   ├── BaseTest.java
│                   ├── GreenKartTest.java
│                   ├── Task1_OpenWebsite.java
│                   ├── Task2_SearchProduct.java
│                   ├── Task3_IncreaseQuantity.java
│                   ├── Task4_AddToCart.java
│                   ├── Task5_AddAnotherProduct.java
│                   ├── Task6_VerifyCart.java
│                   ├── Task7_VerifyTotal.java
│                   ├── Task8_Checkout.java
│                   ├── Task9_PromoCode.java
│                   └── Task10_PlaceOrder.java
│
├── pom.xml
└── README.md

## Automation Tasks

The project contains the following 10 automation tasks:

| Task | Description |
|---|---|
| Task 1 | Open GreenKart Website |
| Task 2 | Search Product |
| Task 3 | Increase Product Quantity |
| Task 4 | Add Product to Cart |
| Task 5 | Add Another Product |
| Task 6 | Verify Cart Details |
| Task 7 | Verify Cart Total |
| Task 8 | Checkout Testing |
| Task 9 | Promo Code Testing |
| Task 10 | Place Order Testing |

## Setup Instructions

### 1. Clone the Repository

git clone https://github.com/meetgokani007-cmyk/GreenKart-Selenium.git

### 2. Open Project Folder

cd GreenKart-Selenium

### 3. Check Java Version

java -version

Java 17 or above is required.

### 4. Compile the Project

mvn clean compile

## Run Automation Tests

Run individual tasks using the following commands.

### Task 1 - Open Website

mvn exec:java -Dexec.mainClass="com.greenkart.Task1_OpenWebsite"

### Task 2 - Search Product

mvn exec:java -Dexec.mainClass="com.greenkart.Task2_SearchProduct"

### Task 3 - Increase Quantity

mvn exec:java -Dexec.mainClass="com.greenkart.Task3_IncreaseQuantity"

### Task 4 - Add to Cart

mvn exec:java -Dexec.mainClass="com.greenkart.Task4_AddToCart"

### Task 5 - Add Another Product

mvn exec:java -Dexec.mainClass="com.greenkart.Task5_AddAnotherProduct"

### Task 6 - Verify Cart

mvn exec:java -Dexec.mainClass="com.greenkart.Task6_VerifyCart"

### Task 7 - Verify Total

mvn exec:java -Dexec.mainClass="com.greenkart.Task7_VerifyTotal"

### Task 8 - Checkout

mvn exec:java -Dexec.mainClass="com.greenkart.Task8_Checkout"

### Task 9 - Promo Code

mvn exec:java -Dexec.mainClass="com.greenkart.Task9_PromoCode"

### Task 10 - Place Order

mvn exec:java -Dexec.mainClass="com.greenkart.Task10_PlaceOrder"

## Concepts Practised

- Selenium WebDriver
- Web Element Locators
- XPath and CSS Selectors
- Explicit Waits
- JavaScript Executor
- Dropdown Handling
- Product Search and Cart Operations
- Checkout Process
- Promo Code Validation
- Exception Handling
- Maven Project Management

## Author

Meet Gokani

Computer Engineering Student

GitHub: https://github.com/meetgokani007-cmyk

## Disclaimer

This project is created for learning and practice purposes using a demo shopping website.
