# Travel Website Automation Framework

A comprehensive automation framework built using Page Object Model (POM) design pattern for testing travel website functionality.

## 🚀 Project Overview

This framework automates the flight booking process on MakeMyTrip, demonstrating best practices in test automation including:
- Page Object Model design pattern
- TestNG for test execution
- Maven for dependency management
- Selenium WebDriver for browser automation

## 📋 Prerequisites

- Java JDK 25
- Maven 3.9.11
- Chrome/Firefox browser installed
- Git (for version control)

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 25 | Programming Language |
| Selenium | 4.15.0 | Browser Automation |
| TestNG | 7.8.0 | Testing Framework |
| Maven | 3.9.11 | Build Management |
| WebDriverManager | 5.6.2 | Driver Management |

## 📁 Project Structure

```
travel-automation-framework/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/infrrd/automation/
│   │           ├── pages/
│   │           │   ├── BasePage.java
│   │           │   ├── FlightsPage.java
│   │           │   └── GooglePage.java
│   │           └── utils/
│   │               └── ConfigReader.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/infrrd/automation/tests/
│       │       ├── BaseTest.java
│       │       └── FlightBookingTest.java
│       └── resources/
│           └── config.properties
│
├── testng.xml
├── pom.xml
└── README.md
```

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone "https://github.com/Muskan3909/travel-automation-framework"
cd travel-automation-framework
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Configure Test Data
Edit `src/test/resources/config.properties` to customize:
- Browser type (chrome/firefox)
- Source and destination cities
- Application URL

### 4. Run Tests

#### Run all tests:
```bash
mvn test
```

#### Run specific test suite:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

#### Run from IDE:
- Right-click on `testng.xml`
- Select "Run As" → "TestNG Suite"

## 🧪 Test Scenarios

### Test 1: Flight Search & Price Comparison
- Navigate to MakeMyTrip
- Go to Flights section
- Enter source city (Bangalore)
- Enter destination city (Delhi)
- Select date for next month (15th)
- Click Search
- Identify and print cheapest flight details
- Identify and print second cheapest flight details

### Test 2: Multi-Tab Navigation
- Open new browser tab
- Switch to new tab
- Navigate to Google
- Perform search query
- Verify search results

### Test 3: Additional Scenario
- Search flights for different route (Mumbai to Goa)
- Verify results page loaded
- Validate URL contains "flight"

## 📊 Test Execution Flow

```
1. BaseTest.setUp()
   └── Initialize WebDriver
   └── Configure browser options
   └── Maximize window

2. Test Execution
   └── Navigate to application
   └── Perform actions using Page Objects
   └── Assert expected results

3. BaseTest.tearDown()
   └── Close browser
   └── Clean up resources
```

## 🎯 Key Features

### Page Object Model Implementation
- **BasePage**: Contains common methods used across all pages
- **FlightsPage**: Encapsulates all flight-related elements and actions
- **GooglePage**: Handles Google search functionality

### Robust Waiting Mechanisms
- Explicit waits for element visibility
- Implicit waits for page loading
- Custom wait utilities

### Configuration Management
- Externalized test data in properties file
- Environment-specific configurations
- Easy parameter modification

### Error Handling
- Try-catch blocks for exception handling
- Descriptive error messages
- Graceful failure recovery

## 🔍 Locator Strategy

The framework uses multiple locator strategies:
- XPath for complex element identification
- CSS Selectors for performance
- ID/Name for stable elements
- PageFactory annotations for initialization

## 📈 Reporting

Test execution generates:
- Console output with detailed logs
- TestNG HTML reports in `test-output/` directory
- Success/Failure status for each test

## 🐛 Troubleshooting

### Common Issues and Solutions

**Issue**: WebDriver not found
```bash
Solution: Run 'mvn clean install' to download WebDriverManager
```

**Issue**: Element not clickable
```bash
Solution: Framework includes wait mechanisms and JavaScript click fallback
```

**Issue**: Tests failing due to pop-ups
```bash
Solution: Browser options configured to disable notifications and pop-ups
```

## 📝 Best Practices Implemented

1. **Separation of Concerns**: Page Objects separate test logic from page structure
2. **DRY Principle**: Reusable methods in BasePage
3. **Maintainability**: Centralized configuration management
4. **Scalability**: Easy to add new page objects and tests
5. **Readability**: Clear naming conventions and code structure

## 🔄 Continuous Integration

This framework is CI/CD ready and can be integrated with:
- Jenkins
- GitHub Actions
- GitLab CI
- Azure DevOps

Sample Jenkins command:
```bash
mvn clean test -Dbrowser=chrome
```

## 👥 Contributors

- MUSKAN KUSHWAHA

## 📄 License

This project is created for interview assessment purposes.

## 📞 Contact

For questions or issues, please contact:
- LinkedIn: [your-linkedin-profile
](https://www.linkedin.com/in/muskan-kushwaha-4a11551ba/)
---

**Note**: This framework demonstrates proficiency in:
- Java programming
- Selenium WebDriver
- TestNG framework
- Maven build tool
- Page Object Model pattern
- Test automation best practices
