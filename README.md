# Mini Employee Database CLI

A lightweight Java Command-Line Interface (CLI) application for managing employee records and basic reporting relationships.

## Overview

Mini Employee Database is a console-based employee management application built with Core Java. It provides a structured way to view, search, filter, update, and remove employee records through an interactive command-line interface.

The application uses Java Collections for in-memory data management and implements basic employee hierarchy handling.

## Key Features

- View complete employee records
- Search employees by multiple fields
- Apply advanced filtering criteria
- Combine multiple search conditions using AND logic
- Update filtered employee records
- Remove employees using name and ID
- Reassign direct reports when an employee is removed
- Maintain employee reporting relationships
- Validate user input
- Interactive command-line menu

## Search Capabilities

Employees can be searched using:

- Name
- Age
- Department
- Designation
- Reporting To

### Supported String Operations

- Equals
- Not Equals
- Starts With
- Ends With
- Contains
- Not Contains

### Supported Age Operations

- Greater Than
- Less Than
- Equals
- Not Equals
- Between

## Project Structure

```text
MiniEmployeeDatabase/
│
├── Employee.java
├── EmployeeDatabase.java
├── Main.java
└── README.md
Employee.java

Defines the employee model and manages employee attributes through encapsulation.

EmployeeDatabase.java

Contains the core application logic for:

Employee data initialization
Record display
Search and filtering
Record updates
Employee removal
Reporting hierarchy management
Main.java

Provides the application entry point and manages the command-line menu and user interaction.

Technology Stack
Technology	Purpose
Java	Application development
Core Java	Application logic
OOP	Code organization and design
ArrayList	In-memory employee storage
Scanner	Console input
Collections Framework	Employee record management
Requirements
Java Development Kit (JDK) 8 or higher

Verify the installation:

java -version
javac -version
Getting Started
Clone the Repository
git clone https://github.com/vino469/CLI.git
Navigate to the Project
cd CLI
Compile
javac *.java
Run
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
Data Management

Employee records are stored using:

ArrayList<Employee>

The current implementation uses in-memory storage. No external database or file system is required.

Data changes are available only during the current application session and are reset when the application is restarted.

Architecture

The application follows a simple separation of responsibilities:

Main.java
    |
    v
EmployeeDatabase.java
    |
    v
Employee.java
Main handles application flow and user interaction.
EmployeeDatabase handles business logic and employee operations.
Employee represents the employee data model.
Limitations
In-memory data storage
No persistent database
Command-line interface only
No authentication or authorization
Employee records are initialized within the application
Future Enhancements
Database integration using MySQL or PostgreSQL
Persistent employee records
Add Employee functionality
Authentication and authorization
Employee salary management
Sorting and pagination
REST API integration
Web-based interface
Employee reporting and analytics
Learning Outcomes

This project demonstrates practical implementation of:

Object-Oriented Programming
Encapsulation
Java Collections
ArrayList
Input handling
Search and filtering logic
Record update and deletion
Exception handling
Basic hierarchical data management
Author

Vinoth Nambi

B.Sc. Information Technology with Data Science
