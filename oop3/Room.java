public class Room {
    private String number;
    private float price;
    private boolean booked;

    public Room(String number, float price) {
        this.number = number;
        this.price = price;
        this.booked = false;
    }

    public String getNumber() { return number; }
    public float getPrice() { return price; }

    public boolean isBooked() { return booked; }
    public void book() { booked = true; }
    public void free() { booked = false; }

    @Override
    public String toString() {
        return "Room " + number + " (BDT " + price + ") " + (booked ? "Booked" : "Available");
    }
}