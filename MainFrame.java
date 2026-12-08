import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** GUI (Bonus): Swing interface with 4 tabs. */
public class MainFrame extends JFrame {
    private final ReservationSystem system = new ReservationSystem();

    private DefaultTableModel flightModel, passengerModel, agentModel, bookingModel;
    private JComboBox<Flight> bookFlightBox;
    private JComboBox<Passenger> bookPassengerBox;
    private JComboBox<String> classBox;
    private JLabel priceLabel, revenueLabel;

    public MainFrame() {
        super("Flight Reservation System");
        system.loadSampleData();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Flights", buildFlightsTab());
        tabs.addTab("Passengers", buildPassengersTab());
        tabs.addTab("Agents", buildAgentsTab());
        tabs.addTab("Book Ticket", buildBookingTab());
        tabs.addTab("Bookings", buildBookingsListTab());
        add(tabs);

        refreshAll();
    }

    // ---------- Flights tab ----------
    private JPanel buildFlightsTab() {
        flightModel = new DefaultTableModel(
                new String[]{"Flight No", "From", "To", "Departure", "Seats", "Available", "Base Price"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(flightModel);

        JTextField no = new JTextField(6), from = new JTextField(8), to = new JTextField(8),
                time = new JTextField(12), seats = new JTextField(4), price = new JTextField(6);
        JButton add = new JButton("Add Flight"), del = new JButton("Delete Selected");

        add.addActionListener(e -> {
            try {
                system.addFlight(new Flight(no.getText(), from.getText(), to.getText(), time.getText(),
                        Integer.parseInt(seats.getText().trim()), Double.parseDouble(price.getText().trim())));
                no.setText(""); from.setText(""); to.setText(""); time.setText("");
                seats.setText(""); price.setText("");
                refreshAll();
            } catch (NumberFormatException ex) {
                error("Seats and price must be numbers");
            } catch (RuntimeException ex) { error(ex.getMessage()); }
        });
        del.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { error("Select a flight first"); return; }
            try { system.removeFlight(system.getFlights().get(r)); refreshAll(); }
            catch (RuntimeException ex) { error(ex.getMessage()); }
        });

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("No:")); form.add(no);
        form.add(new JLabel("From:")); form.add(from);
        form.add(new JLabel("To:")); form.add(to);
        form.add(new JLabel("Time:")); form.add(time);
        form.add(new JLabel("Seats:")); form.add(seats);
        form.add(new JLabel("Price:")); form.add(price);
        form.add(add); form.add(del);

        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    // ---------- Passengers tab ----------
    private JPanel buildPassengersTab() {
        passengerModel = new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Passport"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(passengerModel);

        JTextField id = new JTextField(6), name = new JTextField(12),
                phone = new JTextField(10), passport = new JTextField(9);
        JButton add = new JButton("Add Passenger"), del = new JButton("Delete Selected");

        add.addActionListener(e -> {
            try {
                system.addPassenger(new Passenger(id.getText(), name.getText(), phone.getText(), passport.getText()));
                id.setText(""); name.setText(""); phone.setText(""); passport.setText("");
                refreshAll();
            } catch (RuntimeException ex) { error(ex.getMessage()); }
        });
        del.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { error("Select a passenger first"); return; }
            try { system.removePassenger(system.getPassengers().get(r)); refreshAll(); }
            catch (RuntimeException ex) { error(ex.getMessage()); }
        });

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("ID:")); form.add(id);
        form.add(new JLabel("Name:")); form.add(name);
        form.add(new JLabel("Phone:")); form.add(phone);
        form.add(new JLabel("Passport:")); form.add(passport);
        form.add(add); form.add(del);

        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    // ---------- Agents tab ----------
    private JPanel buildAgentsTab() {
        agentModel = new DefaultTableModel(new String[]{"ID", "Name", "Phone"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(agentModel);

        JTextField id = new JTextField(6), name = new JTextField(12), phone = new JTextField(10);
        JButton add = new JButton("Add Agent"), del = new JButton("Delete Selected");

        add.addActionListener(e -> {
            try {
                system.addAgent(new Agent(id.getText(), name.getText(), phone.getText()));
                id.setText(""); name.setText(""); phone.setText("");
                refreshAll();
            } catch (RuntimeException ex) { error(ex.getMessage()); }
        });
        del.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { error("Select an agent first"); return; }
            system.removeAgent(system.getAgents().get(r));
            refreshAll();
        });

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("ID:")); form.add(id);
        form.add(new JLabel("Name:")); form.add(name);
        form.add(new JLabel("Phone:")); form.add(phone);
        form.add(add); form.add(del);

        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    // ---------- Book ticket tab ----------
    private JPanel buildBookingTab() {
        bookFlightBox = new JComboBox<>();
        bookPassengerBox = new JComboBox<>();
        classBox = new JComboBox<>(new String[]{"Economy", "Business", "First Class"});
        priceLabel = new JLabel("Price: -");
        priceLabel.setFont(priceLabel.getFont().deriveFont(Font.BOLD, 16f));
        JButton book = new JButton("Book Now");

        Runnable updatePrice = () -> {
            Flight f = (Flight) bookFlightBox.getSelectedItem();
            if (f == null) { priceLabel.setText("Price: -"); return; }
            double base = f.getBasePrice();
            String c = (String) classBox.getSelectedItem();
            double price = "Business".equals(c) ? base * 1.8 + 150
                    : "First Class".equals(c) ? base * 2.5 + 300 : base;
            priceLabel.setText(String.format("Price: %.2f", price));
        };
        bookFlightBox.addActionListener(e -> updatePrice.run());
        classBox.addActionListener(e -> updatePrice.run());

        book.addActionListener(e -> {
            Flight f = (Flight) bookFlightBox.getSelectedItem();
            Passenger p = (Passenger) bookPassengerBox.getSelectedItem();
            if (f == null || p == null) { error("Choose a flight and a passenger"); return; }
            try {
                Booking b = system.bookTicket(p, f, (String) classBox.getSelectedItem());
                JOptionPane.showMessageDialog(this,
                        "Booking confirmed!\nBooking: " + b.getBookingId() + "\n" + b.getTicket(),
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (RuntimeException ex) { error(ex.getMessage()); }
        });

        JPanel grid = new JPanel(new GridLayout(5, 2, 10, 15));
        grid.setBorder(BorderFactory.createEmptyBorder(40, 150, 40, 150));
        grid.add(new JLabel("Flight:")); grid.add(bookFlightBox);
        grid.add(new JLabel("Passenger:")); grid.add(bookPassengerBox);
        grid.add(new JLabel("Class:")); grid.add(classBox);
        grid.add(new JLabel()); grid.add(priceLabel);
        grid.add(new JLabel()); grid.add(book);

        JPanel p = new JPanel(new BorderLayout());
        p.add(grid, BorderLayout.CENTER);
        return p;
    }

    // ---------- Bookings tab ----------
    private JPanel buildBookingsListTab() {
        bookingModel = new DefaultTableModel(
                new String[]{"Booking", "Ticket", "Passenger", "Flight", "Class", "Seat", "Price", "Status"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(bookingModel);
        JButton cancel = new JButton("Cancel Selected Booking");
        revenueLabel = new JLabel("Revenue: 0.00");
        revenueLabel.setFont(revenueLabel.getFont().deriveFont(Font.BOLD));

        cancel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { error("Select a booking first"); return; }
            try { system.cancelBooking(system.getBookings().get(r)); refreshAll(); }
            catch (RuntimeException ex) { error(ex.getMessage()); }
        });

        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        south.add(cancel); south.add(revenueLabel);

        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(south, BorderLayout.SOUTH);
        return p;
    }

    // ---------- helpers ----------
    private void refreshAll() {
        flightModel.setRowCount(0);
        for (Flight f : system.getFlights())
            flightModel.addRow(new Object[]{f.getFlightNumber(), f.getOrigin(), f.getDestination(),
                    f.getDepartureTime(), f.getTotalSeats(), f.getAvailableSeats(), f.getBasePrice()});

        passengerModel.setRowCount(0);
        for (Passenger p : system.getPassengers())
            passengerModel.addRow(new Object[]{p.getId(), p.getName(), p.getPhone(), p.getPassportNumber()});

        agentModel.setRowCount(0);
        for (Agent a : system.getAgents())
            agentModel.addRow(new Object[]{a.getId(), a.getName(), a.getPhone()});

        bookingModel.setRowCount(0);
        for (Booking b : system.getBookings()) {
            Ticket t = b.getTicket();
            bookingModel.addRow(new Object[]{b.getBookingId(), t.getTicketId(), t.getPassenger().getName(),
                    t.getFlight().getFlightNumber(), t.getTicketClass(), t.getSeatNumber(),
                    String.format("%.2f", t.calculatePrice()), b.getStatus()});
        }
        revenueLabel.setText(String.format("Revenue: %.2f", system.totalRevenue()));

        Flight selF = (Flight) bookFlightBox.getSelectedItem();
        Passenger selP = (Passenger) bookPassengerBox.getSelectedItem();
        bookFlightBox.removeAllItems();
        for (Flight f : system.getFlights()) bookFlightBox.addItem(f);
        bookPassengerBox.removeAllItems();
        for (Passenger p : system.getPassengers()) bookPassengerBox.addItem(p);
        if (selF != null && system.getFlights().contains(selF)) bookFlightBox.setSelectedItem(selF);
        if (selP != null && system.getPassengers().contains(selP)) bookPassengerBox.setSelectedItem(selP);
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
