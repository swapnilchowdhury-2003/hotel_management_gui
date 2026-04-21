public class RegularCustomer extends Customer {
    private float discountRate;

    public RegularCustomer(String name, String contact, String customerId, String membershipType, float discountRate) {
        super(name, contact, customerId, membershipType);
        this.discountRate = discountRate;
    }

    @Override
    public String toString() {
        return super.toString() + " | Discount: " + discountRate + "%";
    }

    public void displayRegularInfo() {
        System.out.println("Regular Customer: " + name + ", Discount: " + discountRate + "%");
    }
}