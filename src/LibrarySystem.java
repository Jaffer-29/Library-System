import java.util.Scanner;

public class LibrarySystem {

    private static final Scanner in = new Scanner(System.in);
    private static final library myLibrary = new library("COMSATS Library", "Abbottabad");

    public static void main(String[] args) throws Exception {
        myLibrary.addStaff(new Librarian("Sara", "L001"));     // every library starts with one librarian
        System.out.println("\nWelcome to " + myLibrary.getName());

        while (true) {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Staff");
            System.out.println("2. Books");
            System.out.println("3. Members");
            System.out.println("4. Exit");

            switch (readNumber("Enter choice: ")) {
                case 1: staffMenu(); break;
                case 2: bookMenu(); break;
                case 3: memberMenu(); break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default: System.out.println("Please choose 1 to 4.");
            }
        }
    }

    // ---------- Menus ----------

    private static void staffMenu() {
        while (true) {
            System.out.println("\n----- Staff -----");
            System.out.println("1. Add Librarian");
            System.out.println("2. Add Assistant");
            System.out.println("3. View Staff");
            System.out.println("4. Go Back");

            switch (readNumber("Enter choice: ")) {
                case 1: addStaff(new Librarian(readText("Name: "), readText("Staff ID: "))); break;
                case 2: addStaff(new assistant(readText("Name: "), readText("Staff ID: "))); break;
                case 3: myLibrary.displayStaff(); break;
                case 4: return;
                default: System.out.println("Please choose 1 to 4.");
            }
        }
    }

    private static void bookMenu() {
        while (true) {
            System.out.println("\n----- Books -----");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View All Books");
            System.out.println("4. Search Books");
            System.out.println("5. Borrow a Book");
            System.out.println("6. Return a Book");
            System.out.println("7. View Borrowed Books");
            System.out.println("8. Go Back");

            switch (readNumber("Enter choice: ")) {
                case 1: addBook(); break;
                case 2: removeBook(); break;
                case 3: myLibrary.displayBooks(); break;
                case 4: myLibrary.searchBooks(readText("Title or author: ")); break;
                case 5: borrowBook(); break;
                case 6: returnBook(); break;
                case 7: myLibrary.displayBorrowedBooks(); break;
                case 8: return;
                default: System.out.println("Please choose 1 to 8.");
            }
        }
    }

    private static void memberMenu() {
        while (true) {
            System.out.println("\n----- Members -----");
            System.out.println("1. Add Student (5 books)");
            System.out.println("2. Add Faculty (10 books)");
            System.out.println("3. Add External Member (3 books)");
            System.out.println("4. View Members");
            System.out.println("5. Go Back");

            int number = myLibrary.getMembersCount() + 1;
            switch (readNumber("Enter choice: ")) {
                case 1: addMember(new Student(readText("Name: "), "S" + number)); break;
                case 2: addMember(new Faculty(readText("Name: "), "F" + number)); break;
                case 3: addMember(new externalMember(readText("Name: "), "E" + number)); break;
                case 4: myLibrary.displayMembers(); break;
                case 5: return;
                default: System.out.println("Please choose 1 to 5.");
            }
        }
    }

    // ---------- Actions ----------

    private static void addStaff(Staff s) {
        try {
            myLibrary.addStaff(s);
            System.out.println(s.getName() + " joined the staff.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addMember(Member m) {
        myLibrary.addMember(m);
        System.out.println(m.getName() + " joined the library. Member ID: " + m.getID());
    }

    private static void addBook() {
        Book book = new Book(readText("Title: "), readText("Author: "), readText("ISBN: "));
        try {
            myLibrary.getLibrarian().addBook(myLibrary, book);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeBook() {
        Book book = askForBook();
        if (book == null) {
            return;
        }
        try {
            myLibrary.getLibrarian().removeBook(myLibrary, book);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void borrowBook() {
        Member member = askForMember();
        Book book = member == null ? null : askForBook();
        if (book == null) {
            return;
        }
        myLibrary.getStaffAtDesk().assistMember(member);
        try {
            member.borrowBook(book);
            System.out.println(member.getName() + " borrowed \"" + book.getTitle() + "\".");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        Member member = askForMember();
        Book book = member == null ? null : askForBook();
        if (book == null) {
            return;
        }
        try {
            member.returnBook(book);
            System.out.println(member.getName() + " returned \"" + book.getTitle() + "\".");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- Input ----------

    private static Member askForMember() {
        Member member = myLibrary.findMember(readText("Member ID: "));
        if (member == null) {
            System.out.println("Member not found.");
        }
        return member;
    }

    private static Book askForBook() {
        Book book = myLibrary.findBook(readText("Book title or ISBN: "));
        if (book == null) {
            System.out.println("Book not found.");
        }
        return book;
    }

    // Keeps asking until something is typed.
    private static String readText(String question) {
        while (true) {
            System.out.print(question);
            String text = in.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This can't be empty.");
        }
    }

    // Keeps asking until a number is typed, so letters no longer crash the program.
    private static int readNumber(String question) {
        while (true) {
            try {
                return Integer.parseInt(readText(question));
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }
}
