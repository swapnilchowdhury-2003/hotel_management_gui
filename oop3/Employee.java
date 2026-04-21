public class Employee extends Person {
    protected String employeeId;
    protected String position;

    public Employee(String name, String contact, String employeeId, String position) {
        super(name, contact);
        this.employeeId = employeeId;
        this.position = position;
    }

    public void displayEmployeeInfo() {
        System.out.println("Employee: " + name + ", Position: " + position);
    }
}