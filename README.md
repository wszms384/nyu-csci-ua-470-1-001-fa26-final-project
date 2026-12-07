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