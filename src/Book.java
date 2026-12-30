import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Book {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

    private final String title;
    private final String author;
    private final String isbn;
    private Member borrower;            // null when the book is available
    private String lastTransaction;

    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.lastTransaction = "Not borrowed yet";
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public Member getBorrower() {
        return borrower;
    }

    public boolean isBorrowed() {
        return borrower != null;
    }

    public void borrowBook(Member member) throws Exception {
        if (isBorrowed()) {
            throw new Exception("\"" + title + "\" is already borrowed by " + borrower.getName() + ".");
        }
        borrower = member;
        lastTransaction = "Borrowed by " + member.getName() + " on " + LocalDateTime.now().format(TIME);
    }

    public void returnBook(Member member) throws Exception {
        if (borrower != member) {
            throw new Exception(member.getName() + " did not borrow \"" + title + "\".");
        }
        borrower = null;
        lastTransaction = "Returned by " + member.getName() + " on " + LocalDateTime.now().format(TIME);
    }

    public void bookInfo() {
        System.out.printf("%-10s %-28s %-20s %s%n", isbn, title, author,
                isBorrowed() ? "Borrowed" : "Available");
        System.out.println("           " + lastTransaction);
    }
}
