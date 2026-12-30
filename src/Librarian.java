public class Librarian extends Staff {

    Librarian(String name, String id) {
        super(name, id, "Librarian");
    }

    @Override
    public void assistMember(Member member) {
        System.out.println("Librarian " + name + " is helping " + member.getName() + ".");
    }

    @Override
    public String shiftTime() {
        return "10am to 5pm";
    }

    // Only a librarian can add or remove books.
    public void addBook(library l, Book book) throws Exception {
        l.addBook(book);
        System.out.println("Librarian " + name + " added \"" + book.getTitle() + "\".");
    }

    public void removeBook(library l, Book book) throws Exception {
        l.removeBook(book);
        System.out.println("Librarian " + name + " removed \"" + book.getTitle() + "\".");
    }
}
