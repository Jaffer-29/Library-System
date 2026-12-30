# Library Management System

![Java 8+](https://img.shields.io/badge/Java-8%2B-E76F00) ![Console app](https://img.shields.io/badge/App-Console-0284C7) ![OOP](https://img.shields.io/badge/Focus-OOP-D97706)

A Java console app for running a small library. It is built around inheritance, abstraction and polymorphism.

```text
===== Main Menu =====
1. Staff
2. Books
3. Members
4. Exit
Enter choice: 3
...
Ali joined the library. Member ID: S1
...
Librarian Sara is helping Ali.
Ali borrowed "Clean Code".
```

## Features

- **Books:** add, remove, list, and search by title or author
- **Members:** students, faculty and external members, each with their own limit
- **Borrow and return** by book title or ISBN
- **Staff:** librarians and assistants

| Member | Can borrow |
|---|---|
| Student | 5 books |
| Faculty | 10 books |
| External member | 3 books |

**The rules it checks:**

- A book can only be borrowed by one member at a time.
- Only the member who borrowed a book can return it.
- A borrowed book can't be removed from the library.
- Two books can't share an ISBN.

## How OOP is used

| Idea | In this project |
|---|---|
| **Abstraction** | `Member` and `Staff` are abstract, so you always create a specific type |
| **Inheritance** | `Student`, `Faculty` and `externalMember` share the borrowing code in `Member` |
| **Polymorphism** | `role()` and `assistMember()` give a different result for each type |
| **Encapsulation** | A `Book` changes its own borrower, and other classes can't do it directly |
| **Association** | A book knows its borrower, and a member knows their books |

![Class diagram](docs/UML%20Diagrams/Class%20Diagram.png)

## What happens when a book is borrowed

![Borrowing sequence diagram](docs/UML%20Diagrams/Borrowing%20SD.png)

## Run

You need JDK 8 or newer.

```bash
git clone https://github.com/Jaffer-29/Library-System.git
cd Library-System
javac -encoding UTF-8 src/*.java
java -cp src LibrarySystem
```

Data is kept in memory, so it resets when you exit.

## Author

**Muhammad Jaffer**, BS Computer Science, COMSATS University Islamabad, Abbottabad Campus

Object-Oriented Programming assignment
