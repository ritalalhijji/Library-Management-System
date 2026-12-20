# Library Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![OOP](https://img.shields.io/badge/Programming-OOP-blue)
![Interface](https://img.shields.io/badge/Interface-CLI-lightgrey)
![Project](https://img.shields.io/badge/Project-Academic-purple)

## Overview

A console-based Library Management System developed in Java using Object-Oriented Programming (OOP) principles.

The system manages library operations, including book inventory, member registration, borrowing, returns, and persistent data storage.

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

## Project Structure

| File | Responsibility |
| --- | --- |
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
| --- | --- |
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

December 20, 2026

Fixed a book deletion issue that previously prevented books with completed borrowing records from being deleted.

The updated implementation allows returned books to be deleted while preserving their historical borrowing records and preventing deletion during active loans.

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

Developed as a university group project.

I led the Java implementation and contributed to debugging, testing, and subsequent system improvements, with support and feedback from my teammates.

## Author

Rital Hijji