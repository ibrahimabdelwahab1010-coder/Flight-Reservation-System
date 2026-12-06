public class BusinessTicket extends Ticket {
    private static final double LOUNGE_FEE = 150;

    public BusinessTicket(Passenger p, Flight f, int seat) { super(p, f, seat); }

    @Override
    public double calculatePrice() { return getFlight().getBasePrice() * 1.8 + LOUNGE_FEE; }

    @Override
    public String getTicketClass() { return "Business"; }
}
