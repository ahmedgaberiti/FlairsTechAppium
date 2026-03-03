## General Store Mobile Automation

Simple demo project that automates a basic flow in the **General Store** Android app using:

- **Java + Maven**
- **Appium (UiAutomator2)**
- **TestNG**
- **Page Object Model (POM)**
- **JSON test data**
- **Allure reports**

The main test:

- Opens the app
- Selects a country
- Enters a name
- Selects gender
- Taps **Let’s Shop**
- Adds a product to the cart
- Opens the cart and checks the product

---

## Project layout

- `pom.xml` – dependencies + TestNG + Allure
- `testng.xml` – TestNG suite
- `src/test/java/org/example/base/BaseTest.java` – driver setup
- `src/test/java/org/example/pages/` – page objects (landing, product list, cart)
- `src/test/java/org/example/tests/GeneralStoreTest.java` – main test
- `src/test/resources/testdata/general_store_test_data.json` – JSON test data

---

## Requirements

- Java JDK (17+)
- Maven
- Android SDK + emulator or real device
- Node.js + Appium 2:

```bash
npm install -g appium
appium driver install uiautomator2
```

- Allure CLI (for HTML reports), for example on macOS:

```bash
brew install allure
```

---

## Run tests

From the project root:

1. Start emulator / connect device:

```bash
adb devices
```

2. Start Appium server:

```bash
appium server --address 127.0.0.1 --port 4723
```

3. Run tests:

```bash
mvn clean test
```



---

## View Allure report

After tests finish, results are in `target/allure-results`.

- Quick view:

```bash
allure serve target/allure-results
```

**Static HTML report:**

```bash
allure generate target/allure-results -o target/allure-report --clean
```

Open `target/allure-report/index.html` in a browser.


