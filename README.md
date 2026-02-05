# Java SOLID Principles - Refactoring Practice

A comprehensive collection of Java examples demonstrating SOLID principles with both violation and refactored versions.

## 📚 What's Inside

This project contains practical examples of all 5 SOLID principles:

- **SRP** - Single Responsibility Principle
- **OCP** - Open/Closed Principle
- **LSP** - Liskov Substitution Principle
- **ISP** - Interface Segregation Principle
- **DIP** - Dependency Inversion Principle

Each principle includes:
- ❌ **Violation** package - Code that violates the principle
- ✅ **Refactored** package - Properly refactored code following SOLID

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Visual Studio Code with Java Extension Pack

### VS Code Java Extension Pack
Install the "Extension Pack for Java" which includes:
- Language Support for Java
- Debugger for Java
- Test Runner for Java
- Maven for Java
- Project Manager for Java

### Running Examples

1. **Open in VS Code:**
   ```bash
   code java-solid-refactoring-practice
   ```

2. **Navigate to any example** and click "Run" above the main method

3. **Compare violation vs refactored** versions side by side

## 📖 SOLID Principles Overview

### 1. Single Responsibility Principle (SRP)
**"A class should have one, and only one, reason to change."**

- **Violation:** `com.cleancode.srp.violation.UserManager`
  - Handles validation, database, email, and logging in one class

- **Refactored:** `com.cleancode.srp.refactored.*`
  - Separate classes: User, UserValidator, UserRepository, EmailService, Logger, UserService

### 2. Open/Closed Principle (OCP)
**"Software entities should be open for extension but closed for modification."**

- **Violation:** `com.cleancode.ocp.violation.ReportGenerator`
  - Adding new report formats requires modifying the class

- **Refactored:** `com.cleancode.ocp.refactored.*`
  - ReportFormatter interface with pluggable implementations

### 3. Liskov Substitution Principle (LSP)
**"Derived classes must be substitutable for their base classes."**

- **Violation:** `com.cleancode.lsp.violation.Rectangle & Square`
  - Square breaks Rectangle's expected behavior

- **Refactored:** `com.cleancode.lsp.refactored.*`
  - Both implement Shape interface independently

### 4. Interface Segregation Principle (ISP)
**"Clients should not be forced to depend on methods they do not use."**

- **Violation:** `com.cleancode.isp.violation.Worker`
  - Fat interface forces robots to implement eat() and sleep()

- **Refactored:** `com.cleancode.isp.refactored.*`
  - Segregated interfaces: Workable, Eatable, Sleepable

### 5. Dependency Inversion Principle (DIP)
**"Depend on abstractions, not on concretions."**

- **Violation:** `com.cleancode.dip.violation.OrderService`
  - Tightly coupled to MySQLDatabase concrete class

- **Refactored:** `com.cleancode.dip.refactored.*`
  - Database interface with multiple implementations

## 🏋️ Practice Exercise

**File:** `com.cleancode.practice.PaymentProcessor`

This class violates MULTIPLE SOLID principles!

**Your Challenge:**
1. Identify which principles are violated
2. Refactor following SOLID principles
3. Create new classes with proper separation of concerns
4. Use dependency injection
5. Make it extensible for new payment methods

## 🔧 VS Code Refactoring Tools

### Keyboard Shortcuts
- **Extract Method:** `Alt+Shift+M` (select code, then press)
- **Extract Variable:** `Alt+Shift+L`
- **Rename Symbol:** `F2`
- **Inline Variable:** `Alt+Shift+I`

### Right-Click Menu
- Select code → Right-click → "Refactor"
- Available refactorings:
  - Extract to Method
  - Extract to Constant
  - Convert to Lambda
  - Introduce Parameter
  - Inline Variable/Method

### Quick Actions
- Place cursor on code → Click lightbulb 💡 icon
- Or press `Ctrl+.` (Quick Fix)

## 📂 Project Structure

```
java-solid-refactoring-practice/
├── src/main/java/com/cleancode/
│   ├── srp/          # Single Responsibility
│   │   ├── violation/
│   │   └── refactored/
│   ├── ocp/          # Open/Closed
│   │   ├── violation/
│   │   └── refactored/
│   ├── lsp/          # Liskov Substitution
│   │   ├── violation/
│   │   └── refactored/
│   ├── isp/          # Interface Segregation
│   │   ├── violation/
│   │   └── refactored/
│   ├── dip/          # Dependency Inversion
│   │   ├── violation/
│   │   └── refactored/
│   └── practice/     # Your practice exercise
├── .vscode/
│   ├── settings.json
│   └── launch.json
├── pom.xml
├── .gitignore
└── README.md
```

## 🎯 Learning Path

1. **Start with SRP** - Easiest to understand
2. **Move to DIP** - Learn dependency injection
3. **Study OCP** - Understand extension vs modification
4. **Practice ISP** - Learn interface design
5. **Master LSP** - Understand inheritance properly
6. **Challenge yourself** - Refactor PaymentProcessor

## 💡 Tips for Clean Code

1. **Keep classes small** - If it's doing too much, split it
2. **Name things clearly** - No ambiguous names
3. **Use interfaces** - Program to abstractions
4. **Favor composition** - Over inheritance
5. **Test your code** - Refactor with confidence

## 📚 Additional Resources

- **Clean Code** by Robert C. Martin
- **Refactoring** by Martin Fowler
- **Design Patterns** by Gang of Four

## 🤝 How to Practice

1. Read the violation code
2. Identify the problems
3. Look at the refactored version
4. Try refactoring PaymentProcessor yourself
5. Create your own violation examples
6. Refactor real code in your projects

## ⚡ Quick Test

Run any main method to see the examples in action:

```bash
# SRP Example
cd src/main/java
javac com/cleancode/srp/violation/UserManager.java
java com.cleancode.srp.violation.UserManager

# Or use VS Code "Run" button above main() method
```

---

**Happy Refactoring! 🚀**

Remember: Clean code is not written by following rules. Clean code is written by applying principles and having the discipline to continuously improve your code.
