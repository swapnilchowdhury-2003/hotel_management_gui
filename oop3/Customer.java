public class Customer {
    protected String name;
    protected String contact;
    protected String customerId;
    protected String membershipType;

    public Customer(String name, String contact, String customerId, String membershipType) {
        this.name = name;
        this.contact = contact;
        this.customerId = customerId;
        this.membershipType = membershipType;
    }

    public String getName() { return name; }
    public String getContact() { return contact; }
    public String getCustomerId() { return customerId; }
    public String getMembershipType() { return membershipType; }

    @Override
    public String toString() {
        return name + " (" + membershipType + ")";
    }
}