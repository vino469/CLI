# Mini Employee Database

A Java-based console application for managing employee records using Core Java and collection-based data management.

## Features

- View all employee records
- Search employee records using multiple criteria
- Filter records using AND conditions
- Update filtered employee records
- Remove employees using name and ID
- Reassign direct reports when an employee is removed
- Maintain employee reporting relationships
- Menu-driven command-line interface

## Search Criteria

### String Fields

The following fields support:

- Equals
- Not Equals
- Starts With
- Ends With
- Contains
- Not Contains

Supported fields:

- Name
- Department
- Designation
- Reporting To

### Age Field

Age supports:

- Greater Than
- Less Than
- Equals
- Not Equals
- Between

Multiple criteria can be combined to perform more specific searches.

## Project Structure

```text
MiniEmployeeDatabase/
│
├── Employee.java
├── EmployeeDatabase.java
├── Main.java
└── README.md
Employee.java

Defines the employee model and contains:

Employee properties
Getters and setters
Record display methods
EmployeeDatabase.java

Contains the core application logic:

Employee data initialization
Record display
Search and filtering
Record updates
Employee removal
Reporting hierarchy management
Main.java

Provides the application entry point and menu-driven console interface.

Technologies
Java
Core Java
Object-Oriented Programming
Collections Framework
ArrayList
List
Scanner
Exception Handling
Requirements
Java JDK 8 or later

Verify the Java installation:

java -version
javac -version
Installation

Clone the repository:

git clone <your-repository-url>

Navigate to the project directory:

cd MiniEmployeeDatabase
Compile

Compile all Java source files:

javac *.java
Run

Start the application:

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

The application uses an ArrayList to store employee records.

Employee data is currently initialized directly in the application and is maintained in memory during runtime.

No external database or file storage is required.

Employee Hierarchy

Each employee record contains a Reporting To field that represents the employee's manager.

When an employee with direct reports is removed, the application provides an option to assign those employees to a replacement manager.

If no replacement manager is provided, the direct reports are automatically assigned to the removed employee's manager.

Limitations
Data is stored only in memory.
Records are reset when the application is restarted.
No external database is currently connected.
The application uses a command-line interface.
Future Improvements

Possible enhancements include:

MySQL or PostgreSQL database integration
Add Employee functionality
Persistent data storage
Employee authentication
Salary and contact information
Sorting and pagination
REST API integration
Web-based interface
Purpose

This project demonstrates practical application of Core Java concepts including object-oriented programming, collections, console input handling, searching, filtering, updating, deletion, and basic hierarchical data management.

Author

Vinoth Nambi

B.Sc. Information Technology with Data Science
