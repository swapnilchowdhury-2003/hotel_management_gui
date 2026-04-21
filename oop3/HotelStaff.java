public class HotelStaff extends Employee {
    private String staffRole;

    public HotelStaff(String name, String contact, String employeeId, String position, String staffRole) {
        super(name, contact, employeeId, position);
        this.staffRole = staffRole;
    }

    public void displayGuestInfo() {
        System.out.println("Staff: " + name + ", Role: " + staffRole);
    }
}