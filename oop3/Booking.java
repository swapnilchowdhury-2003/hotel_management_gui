import java.util.Date;

public class Booking {
   private Date checkInDate;
  private Date checkOutDate;
    private float totalCost;
    private Customer customer;
    private Room room;

    public Booking(Customer customer, Room room, Date checkInDate, Date checkOutDate, float totalCost) {
        this.customer = customer;
        this.room = room;
       this.checkInDate = checkInDate;
       this.checkOutDate = checkOutDate;
        this.totalCost = totalCost;
        room.book();
    }

    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }
   public Date getCheckInDate() { return checkInDate; }
    public Date getCheckOutDate() { return checkOutDate; }
    public float getTotalCost() { return totalCost; }

    @Override
    public String toString() {
        return "Customer: " + customer.toString() +
                " | Room: " + room.getNumber() +
                " | Check-in: " + checkInDate +
                " | Check-out: " + checkOutDate +
                " | Cost: BDT" + totalCost;
    }

    public void displayBookingInfo() {
        System.out.println(toString());
    }
}