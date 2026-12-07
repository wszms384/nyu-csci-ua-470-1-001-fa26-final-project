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
| Overview          | User logs in with a username and password; on success the system loads local CSV data and opens the main window. For invalid credentials, show an error, stay on the login window. |
| Related use cases | Includes UC01: Load Data. |
| Actors            | User |


**UC2: Add Book**

| UC Reference Name | UC2: Add Book |
|-------------------|---------------|
| Overview          | User adds a new book record; the system validates and persists it to CSV. For duplicate ISBN or empty field, show an error, keep the input. |
| Related use cases | Includes UC12: Save Data. |
| Actors            | User |

**UC3: Edit Book**

| UC Reference Name | UC3: Edit Book |
|-------------------|----------------|
| Overview          | User modifies the title and/or author of an existing book. For empty or invalid field, show an error. |
| Related use cases | Extends UC5: View Book List. Includes UC12: Save Data. |
| Actors            | User |

**UC4: Delete Book**

| UC Reference Name | UC4: Delete Book |
|-------------------|------------------|
| Overview          | User deletes a selected book. For loaned book, show an error. |
| Related use cases | Extends UC5: View Book List. Includes UC12: Save Data. |
| Actors            | User |

**UC5: View Book List**

| UC Reference Name | UC5: View Book List |
|-------------------|---------------------|
| Overview          | User views all books and their availability status. |
| Related use cases | Extended by UC3: Edit Book and UC4: Delete Book. |
| Actors            | User |

**UC6: Search Book**

| UC Reference Name | UC6: Search Book |
|-------------------|------------------|
| Overview          | User searches for books by title, author, or ISBN. |
| Related use cases | Includes UC10: View Search Result. |
| Actors            | User |

**UC7: Borrow Book**

| UC Reference Name | UC7: Borrow Book |
|-------------------|------------------|
| Overview          | User issues a loan for a member, creates a loan record, and updates the book status. 
For book already on loan, show an error. For invalid due date, show an error. |
| Related use cases | Extends UC10: View Search Result. Includes UC12: Save Data. |
| Actors            | User |

**UC8: Return Book**

| UC Reference Name | UC8: Return Book |
|-------------------|------------------|
| Overview          | User returns a book, records the return date, and restores the book's availability. |
| Related use cases | Extends UC10: View Search Result. Includes UC12: Save Data. |
| Actors            | User |

**UC9: View Loan List**

| UC Reference Name | UC9: View Loan List |
|-------------------|------------------------|
| Overview          | User views all loan records; for each outstanding loan the system determines whether it is overdue and highlights it. |
| Related use cases | None |
| Actors            | User |

**UC10: View Search Result**

| UC Reference Name | UC10: View Search Result |
|-------------------|--------------------------|
| Overview          | User views the search result; borrow/return the searched books. |
| Related use cases | Extended by UC7: Borrow Book and UC8: Return Book. |
| Actors            | User |

**UC11: Load Data**

| UC Reference Name | UC11: Load Data |
|-------------------|-----------------|
| Overview          | Load books and loan records from CSV files. |
| Related use cases | Included by UC1: Login |
| Actors            | User |

**UC12: Save Data**

| UC Reference Name | UC12: Save Data |
|-------------------|-----------------|
| Overview          | Save books and loan records to CSV files. |
| Related use cases | Included by UC2: Add Book, UC3: Edit Book, UC4: Delete Book, UC7: Borrow Book and UC8: Return Book. |
| Actors            | User |

# 3. Sequence Diagrams

There are five sequence diagrams: login sequence diagram, add book sequence diagram,
view book list sequence diagram, search book sequence diagram and view loan list sequence diagram.
The edit and remove book sequence diargrams are drawn with the view book list sequence diagram.
The loan and return book sequence diagrams are draw with the search book sequence diagram.

The sequence diagrams use alt to reflect the interaction logic of **View/Edit/Remove** and **Search/Loan/Return**.

## 3.1 Login Sequence Diagram

![](UML/login_sequence.png)

## 3.2 Add Book Sequence Diagram

![](UML/add_book_sequence.png)

## 3.3 View Book List Sequence Diagram

![](UML/view_book_list_sequence.png)

## 3.4 Search Book Sequence Diagram

![](UML/search_book_sequence.png)

## 3.5 View Loan List Sequence Diagram

![](UML/view_loan_list_sequence.png)

## 4. Class Diagram

**Core classes and responsibility division**

- *Boundary*: gui package. Six GUI windows, include corresponding input fields, table and button event handling methods.
- *Control*: controller package. `LibraryController`, which is responsible for coordinating interfaces and storage.
- *Model*: model package. `Book` and `Loan` for book entity and loan record.
- *Persistence*: storage package. `Storage` for persistence and `FileStorage` using CSV file as an implementation of `Storage`.

![](UML/class.png)