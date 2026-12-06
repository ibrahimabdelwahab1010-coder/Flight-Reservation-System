public class FirstClassTicket extends Ticket {
    private static final double SERVICE_FEE = 300;

    public FirstClassTicket(Passenger p, Flight f, int seat) { super(p, f, seat); }

    @Override
    public double calculatePrice() { return getFlight().getBasePrice() * 2.5 + SERVICE_FEE; }

    @Override
    public String getTicketClass() { return "First Class"; }
}
