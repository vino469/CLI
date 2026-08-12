Mini Employee Database

A Java-based command-line application for managing employee records using Core Java and the Java Collections Framework.

Overview

The Mini Employee Database is a console-based employee management system that allows users to create, view, search, update, and remove employee records.

The application also handles basic reporting relationships when an employee is removed, making it a simple example of using Java collections and object-oriented programming concepts in a real-world application.

Features
Add new employee records
View all employees
Search employees by ID
Search employees by name
Update employee details
Remove employees
Manage employee reporting relationships
Display employee information through a command-line interface
Input validation for user-entered data
Uses Java Collections Framework for data management
Technologies Used
Java
Core Java
Object-Oriented Programming
Java Collections Framework
Command-Line Interface (CLI)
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
CLI

CLI stands for Command-Line Interface.

This application provides a text-based interface where users interact with the employee database by selecting options from a menu.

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

The user enters a number corresponding to the required operation, and the application performs the selected action.

Application Operations
1. Add Employee

Allows the user to create a new employee record by entering details such as:

Employee ID
Employee Name
Designation
Department
Manager/Reporting Employee
2. View Employees

Displays the employee records currently stored in the database.

3. Search Employee

Allows users to find an employee using available search criteria such as employee ID or name.

4. Update Employee

Allows existing employee information to be modified.

5. Remove Employee

Removes an employee from the database.

If the employee has other employees reporting to them, the application updates the reporting relationship accordingly.

6. Exit

Terminates the command-line application.

Concepts Demonstrated

This project demonstrates several important Java concepts:

Classes and Objects
Encapsulation
Constructors
Methods
Conditional Statements
Loops
Exception Handling
ArrayList / HashMap
Java Collections Framework
User Input using Scanner
CRUD Operations
Object-Oriented Programming
How to Run
Prerequisites

Make sure Java is installed on your system.

Check the Java version:

java --version

Check the Java compiler:

javac --version
Clone the Repository
git clone <your-repository-url>

Navigate to the project directory:

cd MiniEmployeeDatabase
Compile the Project
javac src/*.java
Run the Application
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
CRUD Operations
Operation	Description
Create	Add a new employee
Read	View and search employee records
Update	Modify employee information
Delete	Remove an employee
Learning Outcomes

Through this project, the following skills are demonstrated:

Developing a Java CLI application
Applying Object-Oriented Programming principles
Working with Java Collections
Implementing CRUD functionality
Handling user input and validation
Managing relationships between objects
Organizing a Java project for GitHub
Future Improvements

Possible future enhancements include:

Database integration using MySQL or PostgreSQL
Graphical User Interface
REST API integration
Employee authentication
Role-based access control
Advanced employee search and filtering
Export employee records to CSV
Unit testing
Author

Vinoth Nambi M

B.Sc. Information Technology with Data Science
