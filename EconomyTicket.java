
public class EconomyTicket extends Ticket {
    public EconomyTicket(Passenger p, Flight f, int seat) { super(p, f, seat); }

    @Override
    public double calculatePrice() { return getFlight().getBasePrice(); }

    @Override
    public String getTicketClass() { return "Economy"; }
}
