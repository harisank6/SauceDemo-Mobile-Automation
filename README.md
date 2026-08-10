# 📱 SauceDemo Mobile Automation Framework

## 🎯 Objective
This project demonstrates a modular mobile test automation framework built using **Page Object Model (POM)** in **Java** with **Appium v2.x**.  
The framework automates user journeys on the **Sauce Labs Demo Android App**.

---

## 🛠 Tech Stack
- **Language:** Java (JDK 17+)
- **Automation Tool:** Appium (v2.x preferred)
- **Test Runner:** TestNG (or JUnit)
- **Build Tool:** Maven (or Gradle)

---

## 📂 Framework Architecture
- **Base Class:** Handles Appium driver initialization and teardown.
- **Page Objects:** Each screen (Login, Catalog, Cart, Checkout) has a dedicated class with locators and actions.
- **Test Classes:** Contain actual test cases calling page methods.
- **Utilities:** Config reader, driver manager, and reusable helpers.
- **Reports:** TestNG reports + screenshots on failure.

---

## 🧪 Scenarios Automated
1. **[Valid Login & Catalog](ca://s?q=Valid_Login_and_Catalog_Test)**  
   - Log in with `bod@example.com / 10000000`  
   - Assert arrival on Catalog screen  

2. **[E2E Checkout](ca://s?q=End_to_End_Checkout_Test)**  
   - Select product → verify cart badge update  
   - Proceed to Checkout → fill shipping details  
   - Complete order → assert "Checkout Complete" message  

3. **[Negative Flow](ca://s?q=Negative_Login_Test)**  
   - Attempt login with invalid/blank credentials  
   - Assert error validation message  

---

## ⚙️ Prerequisites
- Install **Java JDK 17+**
- Install **Maven** or **Gradle**
- Install **Appium Server v2.x**
- Set up **Android Emulator** or connect a real device
- Download Sauce Labs Demo App `.apk` from [GitHub Releases](https://github.com/saucelabs/sample-app-mobile/releases)

---

## ▶️ How to Run
Clone the repo:
```bash
git clone https://github.com/harisank6/SauceDemo-Mobile-Automation.git
cd SauceDemo-Mobile-Automation
