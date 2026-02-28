S3.03 - Patterns 2
  
# 🎯 Objectives

In this practice we are continuing to learn to identify and build programs using design patterns. The use of patterns 
is fundamental in building extensible and reusable software. The Java language, as well as all software 
frameworks, are built according to the most important software patterns.

#Exercises to Perform

## Level 1

In all exercises, create a project with a Main class or Testing that demonstrates the use of the pattern (with the 
necessary invocations).

###Exercise 1 - Builder Pattern (Fluent Builder style): Restaurant Menu

- Overview
Design and implement a flexible system for building different types of restaurant menus by applying the **Builder** 
design pattern with a fluent interface, following **SOLID** principles. The builder uses a **progressive interface** 
to guide the user through the construction steps in the correct order, ensuring that dependencies are respected 
(e.g., dessert cannot be added before the main course).

- Features
1. Build a menu step by step: starter (optional), main course (mandatory), dessert (optional), drink (optional).
2. Configure dish properties: vegan and/or gluten‑free for any dish; a supplement for the main course.
3. Enforce business rules: main course is required; dessert and coffee are mutually exclusive.
4. Provide a fluent and expressive API without boolean parameters.

- Technical Implementation
1. **Progressive interfaces** – separate interfaces for each step (StarterStep, MainCourseStep, DessertStep, 
DrinkStep) to control the flow.
2. **Option interfaces** (StarterOption, MainCourseOption, DessertOption, DrinkOption) to allow configuration 
of properties.
3. A single implementation class (MenuBuilderImpl) that implements all interfaces and manages the building state.
4. Key methods:
	- withStarter(String name) / skipStarter() – choose or skip the starter.
	- withMainCourse(String name) – mandatory main course.
	- withSupplement(String supplement) – add a supplement to the main course.
	- vegan() / glutenFree() – mark the current dish as vegan or gluten‑free.
	- withDessert(String name) / withCoffee(String name) / skipDessert() – choose dessert, coffee, or skip.
	- withDrink(String name) / skipDrink() – choose or skip the drink.
	- build() – finalize and return the Menu object.
 
## Level 2

### Exercise 1 - Observer: Stock Market Notification System

- Overview
Implementation of a stock market monitoring system that automatically notifies registered brokerage agencies 
whenever stock values change (up or down), using the Observer design pattern to establish a one-to-many 
dependency between objects.

- Features
1. Dynamic subscription and unsubscription of brokerage agencies as observers
2. Automatic notification to all subscribed agencies when stock market fluctuates
3. Clear console output indicating whether the market went UP or DOWN with the new value
4. Real-time updates without coupling the subject to specific observer implementations

- Technical Implementation
1. Subject (Observable):
	a. StockAgent maintains a list of observers and provides methods to attach, detach, and notify them
	b. Encapsulates stock market state (current value)
	c. Triggers notifications automatically on stockMarketUp() and stockMarketDown() callss
2. Observer Interface:
	a.Observer defines the update(String message, double newValue) contract
	b. Enables loose coupling between subject and observers
3. Concrete Observer:
	a. StockBrokerAgency implements the Observer interface
	b. Each agency displays a formatted message when notified of market changes
4. Key Methods:
	a. addObserver(Observer o) – subscribes a new agency
	b. removeObserver(Observer o) – unsubscribes an existing agency
	c. stockMarketUp(double newValue) / stockMarketDown(double newValue) – simulate market movements 
	and trigger notifications
	d. getObserverCount() – utility method for testing subscription status
5. Testing:
	a. Comprehensive JUnit 5 test suite verifies:
		- Proper subscription and unsubscription behavior
		- Correct notification dispatch to all registered observers
		- That unsubscribed observers receive no further updates
		- Accurate stock value updates after each market movement
	b. Console output capture ensures messages match expected format
6. Design Pattern Benefits:
	a. Loose coupling: StockAgent knows only the Observer interface, not concrete agency implementations
	b. Open/Closed Principle: New agency types can be added without modifying existing code
	c. Runtime flexibility: Observers can subscribe/unsubscribe dynamically
	d. Broadcast communication: One state change triggers multiple updates automatically

## Level 3

### Exercise 1 - Strategy Pattern: Report Generation System:

- Overview
Implementation of a flexible report generation system that can produce documents in multiple 
formats (CSV, JSON, HTML, XML, PDF, Excel, Word) using the Strategy design pattern. The system 
demonstrates how to encapsulate different algorithms (report formats) behind a common interface, 
allowing them to be interchangeable at runtime.

- Features
1. Generate reports in 7 different formats: CSV, JSON, HTML, XML, PDF, Excel, Word
2. Easily switch between formats without modifying existing code
3. Add new report formats without changing the core service
4. Demonstrate low coupling between the report service and specific implementations
5. Show runtime strategy switching capability

- Technical Implementation
1. Strategy Pattern Components:
a. Strategy Interface: ReportStrategy defines the contract with generate(String data, String outputPath) method
b. Concrete Strategies: Seven implementations, one for each format:
- CsvReportStrategy - Generates comma-separated value files
- JsonReportStrategy - Creates JSON formatted documents
- HtmlReportStrategy - Produces HTML web pages
- XmlReportStrategy - Generates XML structured data
- PdfReportStrategy - Creates PDF documents (simulated)
- ExcelReportStrategy - Produces spreadsheet files (simulated)
- WordReportStrategy - Creates word processing documents (simulated)
c. Context Class: ReportService accepts any strategy and delegates report generation

- Package Structure:
1. interfaces/ - Contains the ReportStrategy interface
2. impl/ - Houses all concrete strategy implementations
3. service/ - Contains ReportService (context class)

- Testing:
1. Unit Tests: Each strategy has its own test verifying file creation and content format
2. Service Tests: Demonstrate the service working with any strategy implementation
3. Runtime Switching: Tests show changing strategies dynamically
4. Extensibility Demo: Test showing new strategies can be added without modifying existing code

## Technologies Used
- Language: Java
- IDE: IntelliJ IDEA Community Edition
- Version Control: Git

## Development Notes
- Configured **IntelliJ Live Template** (custom "Patterns" group) for automatic Singleton code generation
- Built with **Maven** for dependency management
- Unit tests implemented with **JUnit 5** to verify:
  - Singleton behavior (single instance)
  - Command addition and removal
  - Exception handling (empty history)
  - History display functionality


### Setup
1. Clone the repository: https://github.com/ecantosf/Tasca-S3.01-Patterns-1.git
2. Open the project with IntelliJ IDEA.