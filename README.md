# Mini Employee Database

A simple **Java Console (CLI) Employee Database Application** developed using Core Java.

The application allows users to view employee records, search employees using multiple criteria, update matching records, and remove employees while maintaining reporting relationships.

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
File	Description
Employee.java	Model class representing an employee
EmployeeDatabase.java	Handles employee data, search, update, and removal operations
Main.java	Provides the menu-driven console interface
README.md	Project documentation
Features
1. View All Employee Records

Displays all employees in a formatted table containing:

Employee ID
Name
Age
Department
Designation
Reporting Manager
2. Search and Update Employees

Employees can be searched using different fields:

Name
Age
Department
Designation
Reporting To
String Search Criteria

For text-based fields, the following operations are supported:

Equals
Not Equals
Starts With
Ends With
Contains
Not Contains
Age Search Criteria

For the Age field:

Greater Than (>)
Less Than (<)
Equals (=)
Not Equals (!=)
Between

Multiple search conditions can be combined using AND logic.

After filtering the records, the matching employees can be updated.

3. Remove Employee

An employee can be removed by providing:

Employee Name
Employee ID

If the employee has direct reports, the application provides an option to assign those employees to another manager.

If no replacement manager is provided, the direct reports are automatically assigned to the removed employee's manager.

This helps maintain the reporting hierarchy.

4. Exit

The application can be safely closed using the Exit option from the main menu.

Sample Employee Data

The application starts with predefined employee records such as:

ID    Name                 Age   Department
1     Sriram               45    Management
2     Mukund               43    HR
3     Sebastian            39    Finance
4     Aashritha            32    Product Management
5     Mohammad Rafi        35    HR
6     Anjali Kumar         29    HR
7     Joseph               40    Finance
8     Ramachandran         27    Product Development
9     Abhinaya Shankar     23    Product Development
10    Imran Khan            28    Product Testing

The data is stored in memory using Java ArrayList.

Technologies Used
Java
Core Java
Object-Oriented Programming
ArrayList
List
Scanner
Switch Statement
Loops
Encapsulation
Inner Classes
Requirements

Before running the project, make sure Java Development Kit (JDK) is installed.

Check the Java version:

java -version

Check the Java compiler:

javac -version
Compilation

Open the terminal inside the project folder.

Compile all Java files using:

javac *.java

If compilation is successful, .class files will be generated.

Run the Application

Run the application using:

java Main
Main Menu

The application displays:

==============================
     EMPLOYEE DATABASE
==============================
1. View All Employees
2. Search and Update
3. Remove Employee
4. Exit
==============================
Enter your choice:
Example
View Employees
Enter your choice: 1

--- All Employee Records ---

ID    Name                 Age   Department
1     Sriram               45    Management
2     Mukund               43    HR
3     Sebastian            39    Finance
...
Search Employees

The user can select:

1. Name
2. Age
3. Department
4. Designation
5. Reporting To

The application then provides appropriate search criteria based on the selected field.

Data Storage

This project does not use an external database.

All employee information is:

Hard-coded in EmployeeDatabase.java
Stored in an ArrayList
Maintained only while the application is running

Therefore, any changes made during execution will be lost when the application is closed.

Design

The project follows a simple separation of responsibilities:

Main.java
    |
    v
EmployeeDatabase.java
    |
    v
Employee.java
Employee.java

Responsible for:

Employee properties
Getters and setters
Display methods
EmployeeDatabase.java

Responsible for:

Loading employee data
Displaying records
Searching records
Applying search criteria
Updating records
Removing employees
Managing reporting relationships
Main.java

Responsible for:

Starting the application
Displaying the menu
Reading user input
Calling database operations
Limitations
No permanent database storage
No file storage
Data is reset when the application restarts
Console-based interface only
No authentication or user management
Future Enhancements

The application can be extended with:

MySQL or PostgreSQL database integration
Add new employee functionality
Employee ID validation
Sorting and pagination
File-based data storage
Login and authentication
GUI or web interface
REST API integration
Employee salary and contact information
Department-wise employee reports
How to Run
javac *.java
java Main
Author

Mini Employee Database Project

Developed as a Java Console Application for learning and demonstrating Core Java, collections, object-oriented programming, search/filter operations, and CRUD-style employee management.
