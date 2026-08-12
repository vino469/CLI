# Mini Employee Database

A Java-based console application for managing employee records using Core Java and the Java Collections Framework.

## Overview

The Mini Employee Database provides a simple command-line interface for viewing, searching, updating, and removing employee records.

The application also manages basic employee reporting relationships when an employee is removed.

## Features

- View all employee records
- Search employee records
- Apply multiple search criteria
- Update filtered employee records
- Remove employees using name and ID
- Reassign direct reports when removing an employee
- Maintain employee reporting relationships
- Menu-driven command-line interface

## Search and Filter

The application supports searching using the following fields:

- Name
- Age
- Department
- Designation
- Reporting To

### String Criteria

String fields support:

- Equals
- Not Equals
- Starts With
- Ends With
- Contains
- Not Contains

### Age Criteria

The Age field supports:

- Greater Than
- Less Than
- Equals
- Not Equals
- Between

Multiple criteria can be combined using AND logic.

## Update Functionality

After searching for employees, the matching records can be updated.

Supported fields:

- Name
- Age
- Department
- Designation
- Reporting To

Updates are applied to the currently filtered employee records.

## Employee Removal

Employees can be removed using their:

- Employee Name
- Employee ID

If the employee has direct reports, the application allows the user to provide a replacement manager.

If no replacement manager is provided, the direct reports are automatically assigned to the removed employee's manager.

## Project Structure

```text
MiniEmployeeDatabase/
│
├── Employee.java
├── EmployeeDatabase.java
├── Main.java
└── README.md
Employee.java

Contains the employee model class.

Responsibilities:

Store employee information
Provide getters and setters
Display employee records
EmployeeDatabase.java

Contains the core business logic.

Responsibilities:

Initialize employee data
Display employee records
Search and filter records
Update employee information
Remove employees
Maintain reporting relationships
Main.java

Contains the application entry point.

Responsibilities:

Start the application
Display the main menu
Accept user input
Execute the selected operation
Technologies Used
Java
Core Java
Object-Oriented Programming
Java Collections Framework
ArrayList
List
Scanner
Exception Handling
Requirements
Java Development Kit (JDK) 8 or later

Check the installed Java version:

java -version

Check the Java compiler:

javac -version
Installation

Clone the repository:

git clone <repository-url>

Navigate to the project directory:

cd MiniEmployeeDatabase
Compilation

Compile all Java files:

javac *.java
Execution

Run the application:

java Main
Application Menu
==============================
     EMPLOYEE DATABASE
==============================
1. View All Employees
2. Search and Update
3. Remove Employee
4. Exit
==============================
Enter your choice:
Data Storage

The application currently uses an ArrayList to store employee records.

Employee data is initialized in EmployeeDatabase.java and remains available only while the application is running.

No external database or file storage is required.

Limitations
Data is stored only in memory.
Data is reset when the application is restarted.
No external database is currently connected.
The application is command-line based.
There is no authentication system.
Future Enhancements
MySQL or PostgreSQL database integration
Add Employee functionality
Persistent data storage
Employee authentication
Salary management
Employee contact information
Sorting and pagination
REST API integration
Web-based user interface
Learning Objectives

This project demonstrates practical implementation of:

Classes and Objects
Encapsulation
Constructors
Getters and Setters
Collections
ArrayList
Lists
Loops
Conditional Statements
Switch Statements
Exception Handling
Console Input
Searching and Filtering
Record Updating
Record Deletion
Basic Employee Hierarchy Management
Author

Vinoth Nambi

B.Sc. Information Technology with Data Science
