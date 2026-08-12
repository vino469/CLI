# Mini Employee Database

A Java-based command-line application for managing employee records using Core Java and the Java Collections Framework.

## Overview

Mini Employee Database is a console-based application designed to perform basic employee record management operations.

The application allows users to view, search, filter, update, and remove employee records. It also maintains basic reporting relationships between employees when records are modified or removed.

## Features

- View all employee records
- Search employee records by multiple fields
- Apply multiple search criteria using AND logic
- Update filtered employee records
- Remove employees using employee name and ID
- Reassign direct reports when an employee is removed
- Maintain employee reporting relationships
- Interactive menu-driven command-line interface

## Search and Filter

Employees can be searched using the following fields:

- Name
- Age
- Department
- Designation
- Reporting To

### String Criteria

The following criteria are supported for string fields:

- Equals
- Not Equals
- Starts With
- Ends With
- Contains
- Not Contains

### Age Criteria

The following criteria are supported for the Age field:

- Greater Than
- Less Than
- Equals
- Not Equals
- Between

Multiple criteria can be combined using AND logic to refine search results.

## Update Functionality

After filtering employee records, the application allows users to update the matching records.

Supported fields:

- Name
- Age
- Department
- Designation
- Reporting To

Updates are applied to the records returned by the current search criteria.

## Employee Removal

Employees can be removed by providing:

- Employee Name
- Employee ID

If the employee has direct reports, the application allows the user to specify a replacement manager.

If no replacement manager is provided, the direct reports are automatically assigned to the removed employee's manager.

This ensures that the reporting hierarchy remains consistent.

## Project Structure

```text
MiniEmployeeDatabase/
│
├── Employee.java
├── EmployeeDatabase.java
├── Main.java
└── README.md
Employee.java

The model class representing an employee.

Responsibilities:

Store employee information
Provide getters and setters
Display employee details
EmployeeDatabase.java

Contains the core business logic of the application.

Responsibilities:

Initialize employee records
Display employee records
Search and filter employees
Update employee records
Remove employees
Maintain reporting relationships
Main.java

Contains the application entry point.

Responsibilities:

Start the application
Display the main menu
Accept user input
Execute selected operations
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

Verify Java installation:

java -version

Verify the Java compiler:

javac -version
Installation

Clone the repository:

git clone https://github.com/vino469/CLI.git

Navigate to the project directory:

cd CLI
Compilation

Compile all Java source files:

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

The application uses Java's ArrayList to store employee records.

Employee data is initialized in EmployeeDatabase.java and is maintained in memory during application execution.

The current version does not use an external database or persistent file storage.

Any changes made during execution will be lost when the application is closed.

Limitations
Data is stored only in memory
Data is reset when the application restarts
No external database integration
Command-line interface only
No authentication or authorization
No persistent data storage
Future Enhancements

Potential improvements include:

MySQL or PostgreSQL database integration
Add Employee functionality
Persistent data storage
Employee authentication and authorization
Salary management
Employee contact information
Sorting and pagination
REST API integration
Web-based user interface
Employee reports and analytics
Learning Objectives

This project demonstrates practical implementation of:

Object-Oriented Programming
Classes and Objects
Encapsulation
Constructors
Getters and Setters
Java Collections
ArrayList
Methods
Loops
Conditional Statements
Switch Statements
Exception Handling
Console Input Handling
Searching and Filtering
Record Updating
Record Deletion
Employee Hierarchy Management
Author

Vinoth Nambi

B.Sc. Information Technology with Data Science
