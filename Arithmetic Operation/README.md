# Arithmetic Operations Using User-Defined Packages (Advanced Java)

## 📌 Aim
To create **separate user-defined packages** for each arithmetic operation and use them in a main Java program using **Advanced Java concepts**.

---

## 📂 Project Structure
ArithmeticPackages
│
├── addition
│ └── Add.java
│
├── subtraction
│ └── Subtract.java
│
├── multiplication
│ └── Multiply.java
│
├── division
│ └── Divide.java
│
└── MainArithmetic.java

yaml
Copy code

---

## 📦 Package Description

### 1️⃣ Package: `addition`
**Class:** `Add`  
**Method:** `add(int a, int b)`  
**Description:**  
Performs addition of two integers.

---

### 2️⃣ Package: `subtraction`
**Class:** `Subtract`  
**Method:** `subtract(int a, int b)`  
**Description:**  
Performs subtraction of two integers.

---

### 3️⃣ Package: `multiplication`
**Class:** `Multiply`  
**Method:** `multiply(int a, int b)`  
**Description:**  
Performs multiplication of two integers.

---

### 4️⃣ Package: `division`
**Class:** `Divide`  
**Method:** `divide(int a, int b)`  
**Description:**  
Performs division of two integers and handles division by zero.

---

## ▶ Main Program
**File:** `MainArithmetic.java`

**Description:**  
- Imports all user-defined packages  
- Accepts input from the user  
- Calls methods from each package  
- Displays the results of arithmetic operations  

---

## 🛠 Technologies Used
- Java  
- Advanced Java (Packages)  
- JDK  
- Scanner class  

---

## 📌 Concepts Covered
- User-Defined Packages  
- Package Importing  
- Modular Programming  
- Object-Oriented Programming  

---

## ✅ Sample Output
Enter first number: 10
Enter second number: 5

Arithmetic Operations:
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2.0

yaml
Copy code

---

## 🎯 Conclusion
This project demonstrates how **user-defined packages** can be used to organize Java programs efficiently. Each arithmetic operation is implemented in a separate package, improving **code reusability, readability, and modularity**.

---

## 👩‍🎓 Course Details
**Course:** BSc ECS-III (SEM-VI)  
**Subject:** Advanced Java  

---