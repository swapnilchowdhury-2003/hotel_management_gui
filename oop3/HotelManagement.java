import javax.swing.*;
import java.awt.*;
import java.util.*;

public class HotelManagement extends JFrame {

    private java.util.List<Room> rooms = new ArrayList<>();
    private java.util.List<Booking> bookings = new ArrayList<>();

    private DefaultListModel<String> roomModel = new DefaultListModel<>();
    private DefaultListModel<String> bookingModel = new DefaultListModel<>();

    private JTextField nameField, contactField;
    private JComboBox<String> roomBox, customerTypeBox;
    private JList<String> roomList, bookingList;

    public HotelManagement() {
        setTitle("Hotel Management System");
        setSize(700,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sample rooms
        rooms.add(new Room("101",1000));
        rooms.add(new Room("104",1000));
        rooms.add(new Room("105",1000));
        rooms.add(new Room("102",1500));
        rooms.add(new Room("107",1500));
        rooms.add(new Room("106",1500));
        rooms.add(new Room("103",2000));

        setLayout(new GridLayout(1,3));

        add(createBookingPanel());
        add(createRoomPanel());
        add(createBookingListPanel());

        refreshRooms();
    }

    private JPanel createBookingPanel(){
        JPanel panel = new JPanel(new GridLayout(12,1));

        panel.add(new JLabel("Customer Name"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Contact"));
        contactField = new JTextField();
        panel.add(contactField);

        panel.add(new JLabel("Customer Type"));
        customerTypeBox = new JComboBox<>(new String[]{"Regular","Premium"});
        panel.add(customerTypeBox);

        panel.add(new JLabel("Select Room"));
        roomBox = new JComboBox<>();
        panel.add(roomBox);

        JButton bookBtn = new JButton("Book Room");
        JButton cancelBtn = new JButton("Cancel Room");
        panel.add(bookBtn);
        panel.add(cancelBtn);

        bookBtn.addActionListener(e -> bookRoom());
        cancelBtn.addActionListener(e -> cancelRoom());

        return panel;
    }

    private JPanel createRoomPanel(){
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Room Status"),BorderLayout.NORTH);

        roomList = new JList<>(roomModel);
        panel.add(new JScrollPane(roomList));

        return panel;
    }

    private JPanel createBookingListPanel(){
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Bookings"),BorderLayout.NORTH);

        bookingList = new JList<>(bookingModel);
        panel.add(new JScrollPane(bookingList));

        return panel;
    }

    private void bookRoom(){
        String name = nameField.getText();
        String contact = contactField.getText();
        String roomLabel = (String)roomBox.getSelectedItem();
        String type = (String)customerTypeBox.getSelectedItem();

        if(name.isEmpty() || contact.isEmpty()){
            JOptionPane.showMessageDialog(this,"Enter name & contact");
            return;
        }

        Room room = getRoom(roomLabel);
        if(room.isBooked()){
            JOptionPane.showMessageDialog(this,"Room already booked");
            return;
        }

        Customer customer;
        if(type.equals("Premium")){
            customer = new PremiumCustomer(name, contact, UUID.randomUUID().toString(), "Premium", 100, true);
        } else {
            customer = new RegularCustomer(name, contact, UUID.randomUUID().toString(), "Regular", 10.0f);
        }

       Date checkIn = new Date(); // today
       Date checkOut = new Date(checkIn.getTime() + (2 * 24 * 60 * 60 * 1000)); // +2 days
       float cost = room.getPrice() * 2;

        Booking booking = new Booking(customer, room,checkIn, checkOut, cost);
        bookings.add(booking);

        bookingModel.addElement(booking.toString());
        refreshRooms();
    }

    private void cancelRoom(){
        int index = bookingList.getSelectedIndex();
        if(index == -1){
            JOptionPane.showMessageDialog(this,"Select booking to cancel");
            return;
        }

        Booking booking = bookings.get(index);
        booking.getRoom().free();

        bookings.remove(index);
        bookingModel.remove(index);

        refreshRooms();
    }

    private void refreshRooms(){
        roomModel.clear();
        roomBox.removeAllItems();

        for(Room r: rooms){
            roomModel.addElement(r.toString());
            if(!r.isBooked()){
                roomBox.addItem(r.getNumber());
            }
        }
    }

    private Room getRoom(String num){
        for(Room r: rooms){
            if(r.getNumber().equals(num))
                return r;
        }
        return null;
    }

    public static void main(String[] args) {
        new HotelManagement().setVisible(true);
    }
}