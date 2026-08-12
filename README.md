# Mini Employee Database

## Overview

Mini Employee Database is a Java-based console application designed to manage employee records using Core Java.

The application provides functionality to:

- Display all employee records
- Search employees using multiple criteria
- Update employee information
- Remove employees
- Maintain reporting relationships between employees

All employee data is stored in memory using Java collections. No external database is required.

---

## Project Structure

```text
MiniEmployeeDatabase/
│
├── Employee.java
├── EmployeeDatabase.java
├── Main.java
└── README.md
File Description
File	Responsibility
Employee.java	Represents an employee and contains employee attributes, getters, setters, and display methods
EmployeeDatabase.java	Handles employee data, searching, filtering, updating, and removing employees
Main.java	Provides the main menu and handles user interaction
README.md	Contains project documentation
Features
1. View All Employee Records

Displays all employee records in a formatted table.

The displayed information includes:

Employee ID
Name
Age
Department
Designation
Reporting To
2. Search and Update Records

Employees can be searched using the following fields:

Name
Age
Department
Designation
Reporting To
String Field Criteria

The following search operations are available for text fields:

Equals
Not Equals
Starts With
Ends With
Contains
Not Contains
Age Criteria

The following operations are available for the Age field:

Greater Than
Less Than
Equals
Not Equals
Between

Multiple search conditions can be added. When multiple conditions are selected, they are applied using AND logic.

After filtering the records, the matching employees can be updated.

3. Remove Employee

An employee can be removed by providing:

Employee Name
Employee ID

If the employee has direct reports, the application allows the user to specify a replacement manager.

If the replacement manager is left blank, the direct reports are automatically assigned to the removed employee's manager.

This maintains the employee reporting hierarchy.

4. Exit

The Exit option closes the application safely.

Sample Employee Data

The application loads the following initial employee records:

ID	Name	Age	Department	Designation	Reporting To
1	Sriram	45	Management	CEO	-
2	Mukund	43	HR	HR Manager	Sriram
3	Sebastian	39	Finance	Finance Manager	Sriram
4	Aashritha	32	Product Management	Dev Manager	Sriram
5	Mohammad Rafi	35	HR	HR Lead	Mukund
6	Anjali Kumar	29	HR	HR Associate	Mohammad Rafi
7	Joseph	40	Finance	Finance Associate	Sebastian
8	Ramachandran	27	Product Development	Tech Lead	Aashritha
9	Abhinaya Shankar	23	Product Development	System Developer	Ramachandran
10	Imran Khan	28	Product Testing	QA Lead	Ramachandran
Technologies Used
Java
Core Java
Object-Oriented Programming
ArrayList
List
Scanner
Switch Statements
Loops
Encapsulation
Inner Classes
Requirements

The following software is required:

Java Development Kit (JDK)

Verify the Java installation:

java -version

Verify the Java compiler:

javac -version
Compilation

Open a terminal in the project directory and run:

javac *.java

If there are no compilation errors, the project has been compiled successfully.

Running the Application

Run the application using:

java Main
Main Menu

The application displays the following menu:

==============================
     EMPLOYEE DATABASE
==============================
1. View All Employees
2. Search and Update
3. Remove Employee
4. Exit
==============================
Enter your choice:
Search Workflow

The search functionality follows these steps:

Select a field.
Select the required search criteria.
Enter the search value.
View matching employee records.
Add another criterion if required.
Update the filtered records or return to the main menu.

Example:

Select a field to search on:

1. Name
2. Age
3. Department
4. Designation
5. Reporting To
Update Workflow

After searching and filtering employee records:

Select Update Record.
Select the field to update.
Enter the new value.
The update is applied to the currently filtered employee records.
The updated records are displayed.
The user can continue updating or exit.
Remove Workflow

To remove an employee:

Select Remove Employee.
Enter the employee name.
Enter the employee ID.
The application checks whether the employee has direct reports.
If direct reports exist, provide a replacement manager.
Leave the replacement manager blank to automatically assign the reports to the removed employee's manager.
The employee is removed from the employee list.
Data Storage

This application does not use an external database.

Employee data is:

Defined in EmployeeDatabase.java
Stored using ArrayList<Employee>
Maintained in application memory

Any changes made during execution will be lost when the application is closed.

Application Architecture

The application follows a simple three-class structure:

                    Main.java
                       |
                       v
              EmployeeDatabase.java
                       |
                       v
                 Employee.java
Employee.java

Responsible for representing an employee.

Responsibilities include:

Employee attributes
Getters
Setters
Display methods
EmployeeDatabase.java

Responsible for the core application logic.

Responsibilities include:

Loading employee data
Displaying employee records
Searching records
Filtering records
Updating records
Removing records
Maintaining reporting relationships
Main.java

Responsible for application execution and user interaction.

Responsibilities include:

Starting the application
Displaying the main menu
Reading user input
Calling appropriate database operations
Limitations
Data is stored only in memory.
No external database is connected.
Data is lost when the application terminates.
The application is console-based.
There is no authentication system.
There is no persistent file storage.
Future Enhancements

The project can be extended with:

MySQL or PostgreSQL integration
Add Employee functionality
Employee ID validation
Salary management
Employee contact information
Sorting and filtering enhancements
File-based persistence
Authentication and authorization
Graphical user interface
Web-based interface
REST API integration
Department-wise reporting
Compilation and Execution

Use the following commands from the project directory:

javac *.java
java Main
Project Objective

The objective of this project is to demonstrate practical implementation of:

Java classes and objects
Encapsulation
Collections
ArrayList
Methods
Loops
Conditional statements
Exception handling
Console input
Searching and filtering
Record updating
Record deletion
Basic employee hierarchy management
Author

Mini Employee Database

Java Console Application
