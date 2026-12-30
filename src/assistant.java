public class assistant extends Staff {

    assistant(String name, String id) {
        super(name, id, "Assistant");
    }

    @Override
    public void assistMember(Member member) {
        System.out.println("Assistant " + name + " is helping " + member.getName() + ".");
    }

    @Override
    public String shiftTime() {
        return "9am to 5pm";
    }
}
