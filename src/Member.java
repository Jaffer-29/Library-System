import java.util.ArrayList;

public abstract class Member {
    protected String name;
    protected String iD;
    protected int borrowingLimit;
    protected ArrayList<Book> borrowedBooks = new ArrayList<>();

    Member(String name, String iD, int limit) {
        this.name = name;
        this.iD = iD;
        this.borrowingLimit = limit;
    }

    // Each type of member gives its own answer.
    public abstract String role();

    public String getName() {
        return name;
    }

    public String getID() {
        return iD;
    }

    public void borrowBook(Book b) throws Exception {
        if (borrowedBooks.size() >= borrowingLimit) {
            throw new Exception(name + " has reached the limit of " + borrowingLimit + " books.");
        }
        b.borrowBook(this);
        borrowedBooks.add(b);
    }

    public void returnBook(Book b) throws Exception {
        b.returnBook(this);
        borrowedBooks.remove(b);
    }

    public void showInfo() {
        System.out.printf("%-6s %-20s %-16s %d of %d books%n",
                iD, name, role(), borrowedBooks.size(), borrowingLimit);
        for (Book b : borrowedBooks) {
            System.out.println("       - " + b.getTitle());
        }
    }
}
