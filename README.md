


# Automation Exercise Test Suite

Automated testing for [Automation Exercise](https://automationexercise.com/) using Selenium WebDriver and TestNG.

## 🚀 Quick Start

```bash
# Clone and setup
git clone https://github.com/yourusername/automation-exercise-tests.git
cd automation-exercise-tests
mvn clean install

# Run tests via TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

## 🛠️ Tech Stack
**Java** | **Selenium WebDriver** | **TestNG** | **Maven** | **ExtentReports** | **Allure**

## 📊 Reports
- **ExtentReports**: `test-reports/ExtentReport_{timestamp}.html`
- **Allure**: `mvn allure:serve`

## 🧪 Test Coverage
- Complete user signup flow with unique data generation
- Account creation and logout verification
- Data-driven testing with Page Object Model

## 📁 Structure
```
src/
├── main/java/org/example/
│   ├── base/BaseTest.java
│   ├── pages/ (HomePage, SignupPage, AccountPage)
│   └── utils/ExtentReportManager.java
└── test/java/org/example/SignupTest.java
```

**Run tests using `testng.xml` configuration file**

