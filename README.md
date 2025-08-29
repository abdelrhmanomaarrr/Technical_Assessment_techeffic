# Automation Exercise Test Framework

This project implements an automated test suite for the signup functionality of https://automationexercise.com/ using Java, Selenium WebDriver, TestNG, and Allure reporting.

## Framework Architecture

### Design Patterns Used
- **Page Object Model (POM)**: Separates page elements and actions into dedicated classes
- **Data Driven Testing**: Uses randomly generated test data for multiple test iterations
- **Base Test Pattern**: Common setup and teardown functionality in BaseTest class

### Technologies Used
- **Java 11**: Programming language
- **Selenium WebDriver 4.15.0**: Web automation framework
- **TestNG 7.8.0**: Testing framework for test execution and data providers
- **WebDriverManager 5.6.2**: Automatic driver management
- **Allure 2.24.0**: Test reporting framework
- **JavaFaker 1.0.2**: Random test data generation
- **Maven**: Build and dependency management

## Project Structure

```
src/
├── main/java/org/example/
│   ├── pages/
│   │   ├── HomePage.java           # Home page elements and actions
│   │   ├── SignupPage.java         # Signup page elements and actions
│   │   └── AccountPage.java        # Account management page
│   └── utils/
│       └── TestDataGenerator.java  # Random test data generation
└── test/java/org/example/
    ├── base/
    │   └── BaseTest.java           # Base test class with WebDriver setup
    └── SignupTest.java             # Main test class with test scenarios
```

## Test Scenarios

### 1. Complete Signup and Logout Flow
- Navigates to the signup page
- Fills registration form with randomly generated data
- Verifies successful account creation
- Logs out from the website
- Validates successful logout

### 2. Signup with Account Deletion
- Completes the signup process
- Verifies account creation
- Deletes the newly created account
- Validates successful account deletion

## Features

### Data Driven Testing
- Uses `@DataProvider` to generate multiple test datasets
- Each test run uses randomly generated user data
- Tests run with 3 different user datasets by default

### Random Test Data Generation
The framework generates random data for:
- Username and email
- Password (8-16 characters with special characters)
- Personal information (name, address, phone)
- Company details

### Cross-Browser Support
- Chrome (default)
- Firefox
- Edge
- Configurable via TestNG parameters

### Allure Reporting
- Detailed step-by-step reporting
- Screenshots on test failure
- Test categorization with Epic, Feature, and Story annotations
- Rich HTML reports with charts and statistics

## Setup and Installation

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Git

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Technical_Assessment_techeffic
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Run tests**
   ```bash
   mvn test
   ```

4. **Generate Allure report**
   ```bash
   mvn allure:serve
   ```

## Running Tests

### Command Line Execution

**Run all tests:**
```bash
mvn test
```

**Run with specific browser:**
```bash
mvn test -Dbrowser=firefox
```

**Run specific test class:**
```bash
mvn test -Dtest=SignupTest
```

**Run specific test method:**
```bash
mvn test -Dtest=SignupTest#testCompleteSignupAndLogout
```

### IDE Execution
- Import the project as a Maven project
- Right-click on `testng.xml` and select "Run"
- Or run individual test methods from the test class

## Configuration

### Browser Configuration
Modify the `browser` parameter in `testng.xml`:
```xml
<parameter name="browser" value="chrome"/>
```

### Test Data Configuration
Adjust the number of test iterations in `SignupTest.java`:
```java
Object[][] data = new Object[3][1]; // Change 3 to desired number
```

## Reporting

### Allure Reports
After test execution, generate and view Allure reports:
```bash
mvn allure:serve
```

The report includes:
- Test execution summary
- Detailed step-by-step test execution
- Failed test analysis
- Test duration and trends
- Environment information

### TestNG Reports
Basic HTML reports are generated in `target/surefire-reports/`

## Troubleshooting

### Common Issues

1. **WebDriver Issues**
   - WebDriverManager automatically handles driver downloads
   - Ensure your browser is up to date

2. **Element Not Found**
   - The framework uses explicit waits
   - Increase wait times in BaseTest if needed

3. **Test Data Issues**
   - JavaFaker generates realistic random data
   - Email uniqueness is ensured by faker library

### Debug Mode
Enable verbose logging by setting TestNG verbose level:
```xml
<suite name="AutomationExerciseTestSuite" verbose="2">
```

## Best Practices Implemented

1. **Page Object Model**: Clean separation of concerns
2. **Explicit Waits**: Reliable element interactions
3. **Data Driven Testing**: Comprehensive test coverage
4. **Allure Annotations**: Detailed test documentation
5. **Random Data Generation**: Realistic test scenarios
6. **Cross-Browser Testing**: Compatibility validation
7. **Proper Exception Handling**: Robust test execution

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is created for technical assessment purposes.
