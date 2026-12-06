public abstract class Ticket implements Priced {
    private static int counter = 1000;

    private final String ticketId;
    private final Passenger passenger;
    private final Flight flight;
    private final int seatNumber;

    public Ticket(Passenger passenger, Flight flight, int seatNumber) {
        this.ticketId = "T" + (++counter);
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
    }

    public String getTicketId() { return ticketId; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }
    public int getSeatNumber() { return seatNumber; }

    public abstract String getTicketClass();

    @Override
    public String toString() {
        return ticketId + " | " + getTicketClass() + " | Seat " + seatNumber
                + " | " + String.format("%.2f", calculatePrice());
    }
}
