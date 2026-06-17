# Java Backend Learning 📚

A comprehensive Java backend learning project with two sections covering Spring Framework fundamentals and advanced concepts.

## Project Structure

```
Java-Backend-Learning/
├── section-1/                    # Spring Basics & Bean Configuration
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   ├── DemoCompactMainClass.java
│   │   │   │   └── com/uttkarshx/demo/
│   │   │   │       ├── DemoMainClass.java
│   │   │   │       ├── beans/
│   │   │   │       │   └── Vechile.java
│   │   │   │       └── config/
│   │   │   │           └── ProjectConfig.java
│   │   │   └── resources/
│   │   └── test/
│   │       └── java/
│   └── target/
│
├── section-2/                    # Advanced Spring Concepts (Ex1-Ex5)
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/uttkarsh/
│   │   │   │       ├── ex1/     # Basic Lifecycle & Beans
│   │   │   │       ├── ex2/     # Multiple Configurations
│   │   │   │       ├── ex3/     # Advanced Bean Configurations
│   │   │   │       ├── ex4/     # Complex Object Relationships
│   │   │   │       └── ex5/     # Inheritance & Polymorphism
│   │   │   └── resources/
│   │   └── test/
│   │       └── java/
│   └── target/
│
├── .vscode/                      # VSCode Configuration
├── .github/                      # GitHub Configuration
└── README.md                     # This file
```

## Sections Overview

### 📦 Section 1: Spring Basics
Location: `section-1/`

**Core Components:**
- `DemoMainClass.java` - Main Spring application entry point
- `DemoCompactMainClass.java` - Compact version demonstrating core concepts
- `Vechile.java` - Sample bean class
- `ProjectConfig.java` - Spring configuration class

**Topics Covered:**
- Spring Framework initialization
- Bean definition and instantiation
- Component scanning and management
- Basic dependency injection
- Application context setup

### 🚀 Section 2: Advanced Spring Concepts
Location: `section-2/`

Contains 5 progressive examples (Ex1 → Ex5) demonstrating increasingly complex Spring patterns:

#### **Ex1: Basic Bean Lifecycle**
- Simple bean configuration
- Application context initialization
- Bean instantiation patterns

#### **Ex2: Multiple Configurations**
- Working with multiple configuration classes
- Configuration class composition
- Alternative bean definitions
- *Files: `ProjectConfig.java`, `AnotherConfig.java`*

#### **Ex3: Advanced Bean Patterns**
- Dynamic bean creation
- Conditional bean registration
- Configuration profiles

#### **Ex4: Complex Object Relationships**
- Constructor injection patterns
- Object composition and nesting
- Circular dependency handling
- *Files: `Car.java`, `Engine.java`, `Person.java`, `Vehicle.java`*

#### **Ex5: Inheritance & Polymorphism**
- Abstract classes and interfaces in Spring
- Polymorphic bean behavior
- Real-world scenario: Coffee shop with inheritance hierarchy
- *Files: `Coffee.java`, `Cappucino.java`, `Espresso.java`, `CoffeeShop.java`*

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- Git

### Setup

```bash
# Clone the repository
git clone https://github.com/Uttkarshx/Java-Backend-Learning-.git
cd Java-Backend-Learning-

# Navigate to a section
cd section-1
# or
cd section-2
```

### Building the Project

```bash
# Build Section 1
cd section-1
mvn clean install

# Build Section 2
cd section-2
mvn clean install
```

### Running Examples

```bash
# Run Section 1
cd section-1
mvn clean package
java -cp target/classes com.uttkarshx.demo.DemoMainClass

# Run Section 2 Examples
cd section-2
mvn clean package

# Run individual examples
java -cp target/classes com.uttkarsh.ex1.beans.Example_1
java -cp target/classes com.uttkarsh.ex2.beans.Example_2
java -cp target/classes com.uttkarsh.ex3.beans.Example_3
java -cp target/classes com.uttkarsh.ex4.beans.Example_4
java -cp target/classes com.uttkarsh.ex5.beans.config.Example5
```

## Learning Progression

```
Start Here
    ↓
1. Read Section 1 - Understand Spring basics
    ↓
2. Run Section 1 examples
    ↓
3. Study Section 2 - Progress through Ex1 to Ex5
    ↓
4. Run each example incrementally
    ↓
5. Experiment and modify for deeper understanding
```

## Key Concepts Demonstrated

| Concept | Where | Details |
|---------|-------|---------|
| Bean Configuration | Section 1 & 2 | Spring bean definition and management |
| Dependency Injection | Section 2 (Ex4-Ex5) | Constructor and setter injection |
| Configuration Classes | Section 2 (Ex2) | @Configuration and bean factories |
| Component Scanning | Section 1 & 2 | Automatic bean discovery |
| Inheritance | Section 2 (Ex5) | Abstract classes and interfaces |
| Polymorphism | Section 2 (Ex5) | Runtime type resolution |
| Object Composition | Section 2 (Ex4) | Complex object hierarchies |
| Lifecycle Management | Section 2 (Ex1) | Bean initialization and destruction |

## Project Statistics

```
Total Files: 41+
Source Files: ~30 Java classes
Configuration Files: 2 pom.xml
IDEs Configured: VSCode & IntelliJ IDEA
Build System: Maven
```

## Technologies & Frameworks

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 8+ | Programming Language |
| Spring Framework | Latest | Dependency Injection & IoC Container |
| Maven | 3.6+ | Build Automation |
| JUnit | Latest | Testing Framework |

## File Organization

```
Each section follows Maven standard directory layout:
├── src/
│   ├── main/
│   │   ├── java/        # Production source code
│   │   └── resources/   # Configuration files
│   └── test/
│       └── java/        # Test source code
├── pom.xml              # Maven configuration
└── target/              # Compiled output
```

## Recommended Study Order

1. **Start:** `section-1/src/main/java/DemoMainClass.java`
2. **Then:** `section-1/src/main/java/com/uttkarshx/demo/config/ProjectConfig.java`
3. **Progress:** `section-2/Ex1` → `Ex2` → `Ex3` → `Ex4` → `Ex5`
4. **Experiment:** Modify code and re-run to understand behavior changes

## Common Commands

```bash
# Compile only
mvn compile

# Run tests
mvn test

# Package as JAR
mvn package

# Full clean and build
mvn clean install

# Skip tests during build
mvn clean install -DskipTests
```

## Tips for Learning

✅ **Do:**
- Start with Section 1 to grasp fundamentals
- Run each example multiple times
- Modify code and observe changes
- Read configuration classes carefully
- Study the bean lifecycle

❌ **Don't:**
- Skip to Section 2 without understanding Section 1
- Copy code without understanding it
- Ignore error messages
- Modify core Spring annotations randomly

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Build fails | Run `mvn clean install` to reset |
| Classes not found | Ensure you're in correct section directory |
| Port already in use | Change port in configuration files |
| Dependency errors | Run `mvn dependency:resolve` |

## Additional Resources

- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Maven Official Guide](https://maven.apache.org/guides/)
- [Java Dependency Injection](https://en.wikipedia.org/wiki/Dependency_injection)

## Author

**Uttkarsh Srivastava** (@Uttkarshx)

---

## Repository Info

- **Repository**: Java-Backend-Learning-
- **Type**: Learning Project
- **License**: Open Source
- **Last Updated**: June 17, 2026

---

**Happy Learning! 🚀**

For questions or improvements, feel free to open an issue or pull request.
