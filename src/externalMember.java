public class externalMember extends Member {

    externalMember(String name, String id) {
        super(name, id, 3);
    }

    @Override
    public String role() {
        return "External Member";
    }
}
