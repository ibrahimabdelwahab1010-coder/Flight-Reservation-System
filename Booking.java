
public class Booking {
    public enum Status { CONFIRMED, CANCELLED }

    private static int counter = 0;

    private final String bookingId;
    private final Ticket ticket;
    private Status status;

    public Booking(Ticket ticket) {
        this.bookingId = "B" + (++counter);
        this.ticket = ticket;
        this.status = Status.CONFIRMED;
    }

    public String getBookingId() { return bookingId; }
    public Ticket getTicket() { return ticket; }
    public Status getStatus() { return status; }

    public void cancel() {
        if (status == Status.CANCELLED)
            throw new IllegalStateException("Booking already cancelled");
        ticket.getFlight().releaseSeat(ticket.getSeatNumber());
        status = Status.CANCELLED;
    }
}
