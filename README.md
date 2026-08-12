Mini Employee Database CLI
Overview

Mini Employee Database is a Java-based Command-Line Interface (CLI) application developed to manage employee records using Core Java and the Java Collections Framework.

The application allows users to add, view, search, update, and remove employee records through a simple menu-driven interface.

It also manages basic employee reporting relationships when an employee is removed.

Features
Add employee records
View all employee records
Search employees
Update employee information
Remove employees
Manage reporting relationships
Validate user input
Menu-driven command-line interface
Uses Java Collections Framework
Technologies Used
Java
Core Java
Object-Oriented Programming
Java Collections Framework
Command-Line Interface
CLI Application

CLI stands for Command-Line Interface.

This application allows users to interact with the employee database through the terminal.

Example:

=================================
      MINI EMPLOYEE DATABASE
=================================

1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Remove Employee
6. Exit

Enter your choice:

The user selects an option from the menu and provides the required information.

Main Operations
Add Employee

Adds a new employee to the database.

Employee information may include:

Employee ID
Employee Name
Designation
Department
Reporting Manager
View Employees

Displays all employees currently stored in the database.

Search Employee

Allows users to search for employees using available employee information such as ID or name.

Update Employee

Allows users to modify existing employee information.

Remove Employee

Removes an employee from the database.

If other employees are reporting to the removed employee, the application updates the reporting relationship.

Exit

Closes the CLI application.

Java Concepts Used
Classes and Objects
Encapsulation
Constructors
Methods
Conditional Statements
Loops
Exception Handling
ArrayList
HashMap
Java Collections Framework
Scanner
CRUD Operations
Object-Oriented Programming
CRUD Operations
Operation	Description
Create	Add a new employee
Read	View and search employee records
Update	Modify employee information
Delete	Remove an employee
Project Structure
MiniEmployeeDatabase/
│
├── src/
│   ├── Employee.java
│   ├── EmployeeDatabase.java
│   └── Main.java
│
├── README.md
└── .gitignore
How to Run
Prerequisites

Install Java on your system.

Check the installed Java version:

java --version

Check the Java compiler:

javac --version
Clone the Repository
git clone <repository-url>

Navigate to the project directory:

cd MiniEmployeeDatabase
Compile
javac src/*.java
Run
java -cp src Main
Example
=================================
      MINI EMPLOYEE DATABASE
=================================

1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Remove Employee
6. Exit

Enter your choice: 1

Enter Employee ID: 101
Enter Employee Name: Arun
Enter Designation: Software Developer
Enter Department: IT

Employee added successfully.
Learning Outcomes

This project demonstrates the practical use of:

Core Java programming
Object-Oriented Programming
Java Collections
CRUD operations
User input handling
Data validation
Employee relationship management
CLI application development
Future Enhancements
MySQL or PostgreSQL database integration
Graphical User Interface
REST API integration
Employee authentication
Role-based access control
Advanced search and filtering
CSV export functionality
Unit testing
Author

Vinoth Nambi M

B.Sc. Information Technology with Data Science

License

This project is created for educational and learning purposes.
