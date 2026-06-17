# Java Backend Learning 📚

A comprehensive Java backend learning project with two sections covering Spring Framework fundamentals and advanced concepts.

## Project Structure

```
Java-Backend-Learning/
│
├── Section 1/
│   └── demo/
│       ├── pom.xml
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/
│       │   │   │   ├── DemoCompactMainClass.java
│       │   │   │   └── com/uttkarshx/demo/
│       │   │   │       ├── DemoMainClass.java
│       │   │   │       ├── beans/
│       │   │   │       │   └── Vechile.java
│       │   │   │       └── config/
│       │   │   │           └── ProjectConfig.java
│       │   │   └── resources/
│       │   └── test/
│       │       └── java/
│       └── target/
│
├── Section 2/
│   └── demo/
│       ├── pom.xml
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/
│       │   │   │   └── com/uttkarsh/
│       │   │   │       ├── ex1/
│       │   │   │       │   ├── beans/
│       │   │   │       │   │   ├── DemoMainClass.java
│       │   │   │       │   │   ├── Example_1.java
│       │   │   │       │   │   ├── Vehicle.java
│       │   │   │       │   │   └── config/
│       │   │   │       │   │       └── ProjectConfig.java
│       │   │   │       ├── ex2/
│       │   │   │       │   ├── beans/
│       │   │   │       │   │   ├── Example_2.java
│       │   │   │       │   │   ├── Vehicle.java
│       │   │   │       │   │   └── config/
│       │   │   │       │   │       ├── AnotherConfig.java
│       │   │   │       │   │       └── ProjectConfig.java
│       │   │   │       ├── ex3/
│       │   │   │       │   ├── beans/
│       │   │   │       │   │   ├── Example_3.java
│       │   │   │       │   │   ├── Vehicle.java
│       │   │   │       │   │   └── config/
│       │   │   │       │   │       └── ProjectConfig.java
│       │   │   │       ├── ex4/
│       │   │   │       │   ├── beans/
│       │   │   │       │   │   ├── Car.java
│       │   │   │       │   │   ├── Engine.java
│       │   │   │       │   │   ├── Example_4.java
│       │   │   │       │   │   ├── Person.java
│       │   │   │       │   │   ├── Vehicle.java
│       │   │   │       │   │   └── config/
│       │   │   │       │   │       └── ProjectConfig.java
│       │   │   │       └── ex5/
│       │   │   │           ├── beans/
│       │   │   │           │   ├── Cappucino.java
│       │   │   │           │   ├── Coffee.java
│       │   │   │           │   ├── CoffeeShop.java
│       │   │   │           │   ├── Espresso.java
│       │   │   │           │   └── config/
│       │   │   │           │       ├── Example5.java
│       │   │   │           │       └── projectConfig.java
│       │   │   └── resources/
│       │   └── test/
│       │       └── java/
│       └── target/
│
└── .vscode/
    └── settings.json
```

## Sections Overview

### Section 1: Basic Spring Setup
- **DemoMainClass.java**: Core demonstration of Spring bean configuration
- **DemoCompactMainClass.java**: Compact version of the main class
- **Vechile.java**: Sample bean class
- **ProjectConfig.java**: Spring configuration class

**Topics Covered:**
- Spring Framework basics
- Bean configuration and instantiation
- Component scanning
- Dependency injection fundamentals

### Section 2: Advanced Spring Concepts
Contains 5 examples (ex1-ex5) demonstrating progressive Spring concepts:

#### Example 1 (ex1)
- Basic bean lifecycle and configuration
- Vehicle bean example

#### Example 2 (ex2)
- Multiple configuration classes
- Bean management with different configurations
- Examples: `ProjectConfig.java` and `AnotherConfig.java`

#### Example 3 (ex3)
- Advanced bean configurations
- Dynamic bean creation patterns

#### Example 4 (ex4)
- Complex object relationships
- Nested beans and dependencies
- **Classes**: Car.java, Engine.java, Person.java, Vehicle.java
- Demonstrates constructor injection and composition

#### Example 5 (ex5)
- Inheritance and interface implementation
- Coffee shop example with inheritance hierarchy
- **Classes**: Coffee, Cappucino, Espresso, CoffeeShop
- Demonstrates polymorphism and abstraction in Spring context

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- Spring Framework (defined in pom.xml)

### Building the Project

```bash
# Navigate to Section 1
cd "Section 1/demo"
mvn clean install

# Or navigate to Section 2
cd "Section 2/demo"
mvn clean install
```

### Running Examples

Each section contains executable examples that demonstrate Spring concepts:

```bash
# Run Section 1
java -cp target/classes DemoMainClass

# Run Section 2 examples
cd Section 2/demo
java -cp target/classes com.uttkarsh.ex1.beans.Example_1
java -cp target/classes com.uttkarsh.ex2.beans.Example_2
java -cp target/classes com.uttkarsh.ex3.beans.Example_3
java -cp target/classes com.uttkarsh.ex4.beans.Example_4
java -cp target/classes com.uttkarsh.ex5.beans.config.Example5
```

## Learning Path

1. **Start with Section 1** for Spring fundamentals
2. **Progress to Section 2** for advanced concepts
3. **Study Examples Sequentially** (ex1 → ex5) for progressive complexity

## Key Concepts Demonstrated

- ✅ Spring Bean Configuration
- ✅ XML and Annotation-based Configuration
- ✅ Dependency Injection (Constructor, Setter)
- ✅ Component Scanning
- ✅ Bean Lifecycle Management
- ✅ Inheritance and Polymorphism
- ✅ Abstract classes and Interfaces
- ✅ Object Composition

## Project Statistics

- **Total Files**: 41
- **Java Source Files**: Multiple across both sections
- **Configuration Files**: 2 pom.xml (Maven build files)
- **IDE Configuration**: .idea and .vscode settings

## Technologies Used

- **Java**: Core programming language
- **Spring Framework**: Dependency injection and configuration
- **Maven**: Build automation and dependency management

## Notes

- Each section is independent and can be built separately
- Configuration patterns evolve from simple to complex across the examples
- Real-world scenarios are demonstrated (e.g., Coffee shop with inheritance)

## Author

**Uttkarsh Srivastava**

---

**Last Updated**: June 17, 2026

For more information, explore the individual sections and examples!
