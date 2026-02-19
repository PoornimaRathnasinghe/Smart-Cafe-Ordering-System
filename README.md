# ☕ Smart Cafe Ordering System

## 📌 Overview

The **Smart Cafe Ordering System** is a console-based Java application developed to demonstrate the practical implementation of Object-Oriented Design Patterns.

The system simulates a simple café ordering process where users can:

- Select menu items
- Choose payment methods
- Generate order summaries

This project was developed as part of the **Design Patterns assignment**.

---

## 🏗️ Implemented Design Patterns

### 1️⃣ Factory Method Pattern (Creational)

- Used to create different menu items (`Coffee`, `Tea`, `Sandwich`)
- Encapsulates object creation logic
- Promotes loose coupling
- Follows the Open/Closed Principle

### 2️⃣ Strategy Pattern (Behavioral)

- Used to handle multiple payment methods (`Cash`, `Card`, `QR`)
- Allows runtime selection of payment behavior
- Promotes flexibility
- Supports the Open/Closed Principle

---

## 🛠️ Technologies Used

- Java (JDK 17)
- NetBeans IDE
- Mermaid (for UML diagrams)

---

## 📂 Project Structure

```
smartcafe/
│
├── menu/
│   ├── MenuItem.java
│   ├── Coffee.java
│   ├── Tea.java
│   ├── Sandwich.java
│   └── MenuItemFactory.java
│
├── payment/
│   ├── PaymentStrategy.java
│   ├── CashPayment.java
│   ├── CardPayment.java
│   └── QrPayment.java
│
├── order/
│   └── Order.java
│
└── Main.java
```

---

## ▶️ How to Run

1. Clone the repository  
2. Open the project in NetBeans or any Java IDE  
3. Run `Main.java`  
4. Follow the console instructions  

---

## 📚 Concepts Demonstrated

- Object-Oriented Programming (OOP)
- SOLID Principles
- Open/Closed Principle
- Factory Method Pattern
- Strategy Pattern
- Runtime Polymorphism

---

## 🎯 Learning Outcome

This project demonstrates how design patterns improve:

- Code maintainability  
- Scalability  
- Flexibility  
- Separation of concerns  

It provides a practical understanding of applying **Factory Method** and **Strategy** patterns in real-world scenarios.


