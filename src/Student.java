public class Student extends Member {

    Student(String name, String id) {
        super(name, id, 5);
    }

    @Override
    public String role() {
        return "Student";
    }
}
