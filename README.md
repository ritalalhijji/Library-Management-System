# Library Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![OOP](https://img.shields.io/badge/Programming-OOP-blue)
![CLI](https://img.shields.io/badge/Interface-CLI-lightgrey)
![Academic](https://img.shields.io/badge/Project-Academic-purple)

## Overview

A console-based Library Management System developed in Java using Object-Oriented Programming (OOP) principles.

Originally developed as a first-year academic group project at Umm Al-Qura University between January and May 2026.

The system manages library operations, including book inventory, member registration, borrowing, returns, and persistent data storage.

This project represents an early milestone in my software development journey and demonstrates my foundational programming knowledge during my first year of university.

## Key Features

### Book Management

- Add, search, update, sort, and delete books.
- Organize books by category.
- Track book availability.
- Prevent deletion of actively borrowed books.

### Member Management

- Register library members.
- Enforce unique member IDs.
- Track active loans.
- Limit borrowing to 10 books per member.

### Borrowing and Returns

- Record borrowing and return dates.
- Track loan status.
- Allow book deletion after successful return.
- Preserve borrowing history even after book deletion.

### Data Persistence

- Save and reload library data.
- Perform data consistency checks.
- Preserve historical borrowing records across sessions.

### Authentication

- Basic administrator login for educational demonstration.

## Technologies

- Java
- Object-Oriented Programming (OOP)
- File Handling
- Command-Line Interface (CLI)
- Git and GitHub

## Programming Concepts

- Encapsulation
- Inheritance
- Constructors
- Method Overloading
- Exception Handling
- Arrays
- File I/O
- Abstraction
- Enumeration

## Project Structure

| File | Responsibility |
|---|---|
| Main.java | Application entry point and menu |
| Auth.java | Demo authentication |
| LibraryManager.java | Library operations and data management |
| LibraryItem.java | Library item abstraction |
| Book.java | Book information and availability |
| BookCategory.java | Book category enumeration |
| Member.java | Member information and borrowing tracking |
| BorrowRecord.java | Borrowing and return records |

## Getting Started

### Requirements

Java 11 or later (Java 17 recommended).

### Compile and Run

```bash
javac *.java
java Main
```

### Demo Login

- Username: `admin`
- Password: `1234`

These credentials are intended for local educational use only.

## Data Storage

The application uses local text files:

- `books.txt`
- `members.txt`
- `borrow_records.txt`

Data is stored as UTF-8 tab-separated text. The loader also supports simple legacy comma-separated files.

Runtime data files are excluded from Git.

## Testing and Validation

The following scenarios were manually tested:

| Test Scenario | Result |
|---|---|
| Java compilation | Passed |
| Administrator login | Passed |
| Book registration | Passed |
| Book borrowing | Passed |
| Prevent deletion of borrowed books | Passed |
| Book return | Passed |
| Delete returned books | Passed |
| Preserve borrowing history after deletion | Passed |
| Save and reload borrowing history | Passed |

## Latest Improvement

**December 20, 2026**

Fixed a book deletion issue that previously prevented books with completed borrowing records from being deleted.

The updated implementation allows returned books to be deleted while preserving their historical borrowing records and preventing deletion during active loans.

Project documentation was also enhanced to improve readability, technical clarity, and transparency.

Revisiting this early academic project reflects my continued technical growth and commitment to software maintenance, debugging, and improvement.

## Current Limitations

- Maximum of 100 books.
- Maximum of 100 members.
- Maximum of 100 borrowing records.
- Maximum of 10 simultaneous loans per member.
- Completed loans still count toward the borrowing record limit.
- Local file-based storage.
- Hardcoded demonstration credentials.
- No encryption or multi-user roles.

Do not manually modify saved files while the application is running.

This project is an educational demonstration, not a production-ready system.

## Project Contribution

Originally developed as an academic group project during my first year as a Computer Science student at Umm Al-Qura University.

I independently wrote the entire Java codebase and prepared the project report and documentation.

My individual contributions included:

- System design and Java implementation.
- Object-oriented programming and application logic.
- Book and member management functionality.
- Borrowing and return operations.
- File-based data persistence.
- Debugging and system validation.
- Project report and technical documentation.
- Subsequent software maintenance and improvements.

This project represents my early programming experience rather than the full extent of my current technical capabilities.

## Author

**Rital Hijji**

Computer Science Student

Umm Al-Qura University
