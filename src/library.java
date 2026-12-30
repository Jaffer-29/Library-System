import java.util.ArrayList;

public class library {
    private final String name;
    private final String location;
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();
    private final ArrayList<Staff> staff = new ArrayList<>();

    library(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name + ", " + location;
    }

    // ---------- Books ----------

    public void addBook(Book b) throws Exception {
        for (Book other : books) {
            if (other.getIsbn().equalsIgnoreCase(b.getIsbn())) {
                throw new Exception("ISBN " + b.getIsbn() + " is already used by \"" + other.getTitle() + "\".");
            }
        }
        books.add(b);
    }

    public void removeBook(Book b) throws Exception {
        if (b.isBorrowed()) {
            throw new Exception("\"" + b.getTitle() + "\" is with " + b.getBorrower().getName()
                    + ". It must be returned first.");
        }
        books.remove(b);
    }

    // Finds one book by its ISBN or its full title. Returns null if there is none.
    public Book findBook(String text) {
        for (Book b : books) {
            if (b.getIsbn().equalsIgnoreCase(text)) {
                return b;
            }
        }
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }

    public void displayBooks() {
        int available = 0;
        for (Book b : books) {
            if (!b.isBorrowed()) {
                available++;
            }
        }
        System.out.println("Books: " + books.size() + ", available: " + available);
        for (Book b : books) {
            b.bookInfo();
        }
    }

    // Shows every book with the text anywhere in its title or author.
    public void searchBooks(String text) {
        String wanted = text.toLowerCase();
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(wanted) || b.getAuthor().toLowerCase().contains(wanted)) {
                b.bookInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found for \"" + text + "\".");
        }
    }

    public void displayBorrowedBooks() {
        boolean anyBorrowed = false;
        for (Book b : books) {
            if (b.isBorrowed()) {
                System.out.println("- " + b.getTitle() + ", borrowed by " + b.getBorrower().getName());
                anyBorrowed = true;
            }
        }
        if (!anyBorrowed) {
            System.out.println("No books are borrowed right now.");
        }
    }

    // ---------- Members ----------

    public void addMember(Member m) {
        members.add(m);
    }

    public int getMembersCount() {
        return members.size();
    }

    public Member findMember(String id) {
        for (Member m : members) {
            if (m.getID().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    public void displayMembers() {
        System.out.println("Members: " + members.size());
        for (Member m : members) {
            m.showInfo();
        }
    }

    // ---------- Staff ----------

    public void addStaff(Staff s) throws Exception {
        for (Staff other : staff) {
            if (other.getStaffID().equalsIgnoreCase(s.getStaffID())) {
                throw new Exception("ID " + s.getStaffID() + " is already used by " + other.getName() + ".");
            }
        }
        staff.add(s);
    }

    public void displayStaff() {
        System.out.println("Staff: " + staff.size());
        for (Staff s : staff) {
            s.showInfo();
        }
    }

    // The staff member who joined last helps at the desk.
    public Staff getStaffAtDesk() {
        return staff.get(staff.size() - 1);
    }

    public Librarian getLibrarian() {
        for (Staff s : staff) {
            if (s instanceof Librarian) {
                return (Librarian) s;
            }
        }
        return null;
    }
}
