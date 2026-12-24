
# Task 3 – Campus Club Manager

## Overview
Campus Club Manager is a Java-based application designed to represent and manage different roles within a college club. It uses Object-Oriented Programming (OOP) concepts to organize club members and their responsibilities through separate classes.

## Features
- Maintains member details using a common base class.
- Supports three member roles: President, Treasurer, and Volunteer.
- Defines role-specific responsibilities for each member.
- Displays member information and their respective duties.
- Uses inheritance to extend common member properties and behavior.

## Technologies Used
- Java

## OOP Concepts Implemented
- **Encapsulation:** Uses private data members to protect member information.
- **Inheritance:** Extends the base Member class to create specialized roles.
- **Polymorphism:** Allows different member objects to demonstrate role-specific behavior.
- **Classes and Objects:** Represents club members and their roles.

## Project Structure
```text
Task3/
├── Member.java
├── President.java
├── Treasurer.java
├── Volunteer.java
├── CampusClubManager.java
└── README.md
```

## How to Run
Compile the Java files:
```bash
    javac *.java
```
Run the application:
```bash
    java CampusClubManager
```

## Learning Outcome
Gained practical experience in applying OOP principles to build a structured Java application with multiple classes and specialized member roles.

## Sample Output

```text
===== CAMPUS CLUB MANAGER =====

----------------------------
Member ID: 101
Name: Rahul
Email: rahul@gmail.com
Role: President
Responsibility: Leads the club and manages all activities.

----------------------------
Member ID: 102
Name: Prince
Email: prince@gmail.com
Role: Treasurer
Responsibility: Manages club funds, budgets, and expenses.

----------------------------
Member ID: 103
Name: Aman
Email: aman@gmail.com
Role: Volunteer
Responsibility: Helps organize events and supports club activities.

----------------------------
Member ID: 104
Name: Yash
Email: yash@gmail.com
Role: Volunteer
Responsibility: Helps organize events and supports club activities.

===== CLUB SUMMARY =====
Total Club Members: 4
```