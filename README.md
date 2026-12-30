# Library Management System

*My Object-Oriented Programming assignment, later improved with search, safer input and clearer rules.*

![Java 8+](https://img.shields.io/badge/Java-8%2B-E76F00) ![Console app](https://img.shields.io/badge/App-Console-0284C7) ![OOP](https://img.shields.io/badge/Focus-OOP-D97706)

A Java console app that runs a small library. Members borrow and return books, staff help at the desk, and the app makes sure nobody breaks the rules.

## Features

| Area | What you can do |
|---|---|
| **Books** | Add, remove, list, and search by title or author |
| **Members** | Register students, faculty and external members |
| **Borrowing** | Borrow and return by book title or ISBN |
| **Staff** | Add librarians and assistants, and see their shifts |

## Example

Ali is a student and Zara is an external member. The app stops the last two actions:

```text
Member ID: S1
Book title or ISBN: Clean Code
Librarian Sara is helping Ali.
Ali borrowed "Clean Code".

Member ID: E2
Book title or ISBN: Clean Code
Librarian Sara is helping Zara.
Error: "Clean Code" is already borrowed by Ali.

Book title or ISBN: Clean Code
Error: "Clean Code" is with Ali. It must be returned first.
```

## Library rules

- A student can borrow **5** books, faculty **10**, and an external member **3**.
- One book goes to one member at a time.
- Only the member who borrowed a book can return it.
- A borrowed book can't be removed.
- Every book needs its own ISBN.

## OOP in this project

| Idea | Where to see it |
|---|---|
| **Abstraction** | [`Member`](src/Member.java) and [`Staff`](src/Staff.java) are abstract, so you always create a specific type |
| **Inheritance** | `Student`, `Faculty` and `externalMember` share the borrowing code in `Member` and only change the limit and role name |
| **Polymorphism** | `assistMember()` gives a different result for a librarian and an assistant |
| **Encapsulation** | Only a [`Book`](src/Book.java) can change its own borrower |
| **Association** | A book knows its borrower, and a member knows their books |

![Class diagram](docs/UML%20Diagrams/Class%20Diagram.png)

## How borrowing works

The member checks the limit first, then the book checks that it is free. If either check fails, an exception goes back to the menu and nothing changes.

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

**Muhammad Jaffer**
