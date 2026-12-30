public abstract class Staff {
    protected String name;
    protected String staffID;
    protected String role;

    Staff(String name, String staffID, String role) {
        this.name = name;
        this.staffID = staffID;
        this.role = role;
    }

    // Each type of staff does these in its own way.
    public abstract void assistMember(Member member);

    public abstract String shiftTime();

    public String getName() {
        return name;
    }

    public String getStaffID() {
        return staffID;
    }

    public void showInfo() {
        System.out.printf("%-6s %-20s %-16s %s%n", staffID, name, role, shiftTime());
    }
}
