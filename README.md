<h1 align="center">Simple Library Desk System (SLDS)</h1>

# 1. Proposal

## 1.1 Overview

The Simple Library Desk System is a small desktop application for managing basic library book lending.
It has only one role: User. The system allows the user to log in, manage book records, search books, 
borrow books, return books, and view loan records. It will be implemented in Java with a Java Swing 
GUI and will store data in local CSV files using Java file I/O.

## 1.2 Functional Requirements

1. The user shall log in with a username and password.
2. The user shall add, edit, delete, and view book records.
3. The user shall search books by title, author, or ISBN.
4. The user shall borrow a book by entering the member name and due date.
5. The user shall return a book and update its availability.
6. The user shall view all loan records and see whether a loan is overdue.
7. The system shall save books and loan records in local CSV files and load them at startup.

## 1.3 Implementation Plan

- Language: Java. 
- GUI: Java Swing. 
- Persistence: local CSV files via Java I/O. 
- Version control: GitHub.

# 2. Use Cases

## 2.1 Use Case Diagram

![](UML/use_cases.png)

## 2.2 Use Case Description

**UC1: Login**

| UC Reference Name | UC1: Login |
|-------------------|------------|
| Overview          | |
| Related use cases | |
| Actors            | User |


**UC2: Add Book**

| UC Reference Name | UC2: Add Book |
|-------------------|---------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC3: Edit Book**

| UC Reference Name | UC3: Edit Book |
|-------------------|----------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC4: Delete Book**

| UC Reference Name | UC4: Delete Book |
|-------------------|------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC5: View Book List**

| UC Reference Name | UC5: View Book List |
|-------------------|---------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC6: Search Book**

| UC Reference Name | UC6: Search Book |
|-------------------|------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC7: Borrow Book**

| UC Reference Name | UC7: Borrow Book |
|-------------------|------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC8: Return Book**

| UC Reference Name | UC8: Return Book |
|-------------------|------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC9: View Loan Records**

| UC Reference Name | UC9: View Loan Records |
|-------------------|------------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC10: View Search Result**

| UC Reference Name | UC10: View Search Result |
|-------------------|--------------------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC11: Load Data**

| UC Reference Name | UC11: Load Data |
|-------------------|-----------------|
| Overview          | |
| Related use cases | |
| Actors            | User |

**UC12: Save Data**

| UC Reference Name | UC12: Save Data |
|-------------------|-----------------|
| Overview          | |
| Related use cases | |
| Actors            | User |