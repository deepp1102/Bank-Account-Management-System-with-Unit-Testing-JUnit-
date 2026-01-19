# Bank-Account-Management-System-with-Unit-Testing-JUnit-
A Java-based Bank Account Management System implementing core banking operations with unit testing using JUnit 5 and Maven, demonstrating clean architecture and test-driven development principles.

This project is a Java-based Bank Account Management System developed as part of an internship task for the **Intermediate Level (Data & Architecture)** module.  
It demonstrates core banking operations along with **unit testing using JUnit 5** and a clean **Maven-based project structure**.

---

## 📌 Features

- Create a bank account with initial balance  
- Deposit money  
- Withdraw money with validation  
- Balance inquiry  
- Maintain transaction history  
- Custom exception handling for insufficient balance  
- Unit testing using JUnit 5  

---

## 🛠️ Tech Stack

- **Java 17**
- **Maven**
- **JUnit 5**
- **VS Code / macOS**

---

## ⚙️ How to Run the Project

### 1️⃣ Prerequisites

Make sure you have:

- Java 17 or higher  
- Maven installed  

Check versions:

```bash
java -version
mvn -version
```
2️⃣ Run Unit Tests
mvn clean test
Expected output:
Running com.bank.service.BankAccountTest
Tests run: 4, Failures: 0, Errors: 0
BUILD SUCCESS

3️⃣ Run the Application:
mvn compile
java -cp target/classes com.bank.app.Main

Sample output:
Account Holder: Deep
Current Balance: 1300.0

Transaction History:
DEPOSIT | Amount: 500.0 | Balance: 1500.0 | Time: 2026-01-08T13:14:02
WITHDRAW | Amount: 200.0 | Balance: 1300.0 | Time: 2026-01-08T13:14:02
