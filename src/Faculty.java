public class Faculty extends Member {

    Faculty(String name, String id) {
        super(name, id, 10);
    }

    @Override
    public String role() {
        return "Faculty";
    }
}
