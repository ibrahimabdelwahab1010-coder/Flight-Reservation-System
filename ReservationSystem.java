import java.util.ArrayList;
import java.util.List;

public class ReservationSystem {
    private final List<Flight> flights = new ArrayList<>();
    private final List<Passenger> passengers = new ArrayList<>();
    private final List<Agent> agents = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public List<Flight> getFlights() { return flights; }
    public List<Passenger> getPassengers() { return passengers; }
    public List<Agent> getAgents() { return agents; }
    public List<Booking> getBookings() { return bookings; }

    public void addFlight(Flight f) {
        for (Flight x : flights)
            if (x.getFlightNumber().equals(f.getFlightNumber()))
                throw new IllegalArgumentException("Flight number already exists");
        flights.add(f);
    }

    public void removeFlight(Flight f) {
        for (Booking b : bookings)
            if (b.getTicket().getFlight() == f && b.getStatus() == Booking.Status.CONFIRMED)
                throw new IllegalStateException("Flight has active bookings");
        flights.remove(f);
    }

    public void addPassenger(Passenger p) {
        for (Passenger x : passengers)
            if (x.getId().equals(p.getId()))
                throw new IllegalArgumentException("Passenger ID already exists");
        passengers.add(p);
    }

    public void removePassenger(Passenger p) {
        for (Booking b : bookings)
            if (b.getTicket().getPassenger() == p && b.getStatus() == Booking.Status.CONFIRMED)
                throw new IllegalStateException("Passenger has active bookings");
        passengers.remove(p);
    }

    public void addAgent(Agent a) {
        for (Agent x : agents)
            if (x.getId().equals(a.getId()))
                throw new IllegalArgumentException("Agent ID already exists");
        agents.add(a);
    }

    public void removeAgent(Agent a) { agents.remove(a); }

    public Booking bookTicket(Passenger p, Flight f, String ticketClass) {
        int seat = f.reserveSeat();
        Ticket t;
        switch (ticketClass) {
            case "Business":    t = new BusinessTicket(p, f, seat); break;
            case "First Class": t = new FirstClassTicket(p, f, seat); break;
            default:            t = new EconomyTicket(p, f, seat);
        }
        Booking b = new Booking(t);
        bookings.add(b);
        return b;
    }

    public void cancelBooking(Booking b) { b.cancel(); }

    public double totalRevenue() {
        double sum = 0;
        for (Booking b : bookings)
            if (b.getStatus() == Booking.Status.CONFIRMED)
                sum += b.getTicket().calculatePrice();
        return sum;
    }

    public void loadSampleData() {
        addFlight(new Flight("MS100", "Cairo", "Dubai", "2026-12-20 09:30", 5, 400));
        addFlight(new Flight("MS200", "Cairo", "London", "2026-12-22 14:00", 120, 650));
        addFlight(new Flight("MS300", "Cairo", "Jeddah", "2026-12-25 06:15", 80, 250));
        addPassenger(new Passenger("P1", "Ibrahim Abdelwahab Ibrahim", "01010000001", "A1000001"));
        addPassenger(new Passenger("P2", "Ahmed Waleed Abdelhameed Ahmed", "01010000002", "A1000002"));
        addPassenger(new Passenger("P3", "Ahmed Amer Yaseen Eraqi", "01010000003", "A1000003"));
        addPassenger(new Passenger("P4", "Youssef Ahmed Fouad Abdelateef", "01010000004", "A1000004"));
        addPassenger(new Passenger("P5", "Mohamed Mahmoud Ghetany Zidan", "01010000005", "A1000005"));
        addPassenger(new Passenger("P6", "Eman Mohamed Hussien Hussien", "01010000006", "A1000006"));
        addPassenger(new Passenger("P7", "Basmala Nabil Abdelraheem Hassan", "01010000007", "A1000007"));
        addPassenger(new Passenger("P8", "Manar Alaa Eldeen Abdo", "01010000008", "A1000008"));
        addPassenger(new Passenger("P9", "Shahd Mohamed Kadry Mahmoud", "01010000009", "A1000009"));
        addPassenger(new Passenger("P10", "Donya Waleed Salah Marzouk", "01010000010", "A1000010"));
        addAgent(new Agent("A1", "Khaled Mostafa Saleh", "01110000001"));
        addAgent(new Agent("A2", "Nourhan Adel Fathy", "01110000002"));
        addAgent(new Agent("A3", "Omar Hassan Mahdy", "01110000003"));
        addAgent(new Agent("A4", "Salma Tarek Ibrahim", "01110000004"));
        addAgent(new Agent("A5", "Karim Sherif Naguib", "01110000005"));
        addAgent(new Agent("A6", "Mariam Samir Fouad", "01110000006"));
        addAgent(new Agent("A7", "Hesham Gamal Anwar", "01110000007"));
        addAgent(new Agent("A8", "Rania Mohsen Kamel", "01110000008"));
        addAgent(new Agent("A9", "Tamer Essam Lotfy", "01110000009"));
        addAgent(new Agent("A10", "Dina Yasser Gad", "01110000010"));
    }
}
