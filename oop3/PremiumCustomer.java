public class PremiumCustomer extends Customer {
    private int loyaltyPoints;
    private boolean vipStatus;

    public PremiumCustomer(String name, String contact, String customerId, String membershipType, int loyaltyPoints, boolean vipStatus) {
        super(name, contact, customerId, membershipType);
        this.loyaltyPoints = loyaltyPoints;
        this.vipStatus = vipStatus;
    }

    @Override
    public String toString() {
        return super.toString() + " | Points: " + loyaltyPoints + " | VIP: " + vipStatus;
    }

    public void displayPremiumInfo() {
        System.out.println("Premium Customer: " + name + ", Points: " + loyaltyPoints + ", VIP: " + vipStatus);
    }
}