public class Flight {
    private final String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;
    private final int totalSeats;
    private int availableSeats;
    private double basePrice;
    private final boolean[] seatTaken;

    public Flight(String flightNumber, String origin, String destination,
                  String departureTime, int totalSeats, double basePrice) {
        if (flightNumber == null || flightNumber.trim().isEmpty())
            throw new IllegalArgumentException("Flight number cannot be empty");
        if (totalSeats <= 0) throw new IllegalArgumentException("Seats must be > 0");
        if (basePrice <= 0) throw new IllegalArgumentException("Price must be > 0");
        this.flightNumber = flightNumber.trim().toUpperCase();
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.basePrice = basePrice;
        this.seatTaken = new boolean[totalSeats];
    }

    public String getFlightNumber() { return flightNumber; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public double getBasePrice() { return basePrice; }

    public void setOrigin(String origin) { this.origin = origin; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) throw new IllegalArgumentException("Price must be > 0");
        this.basePrice = basePrice;
    }

    public int reserveSeat() {
        if (availableSeats == 0)
            throw new IllegalStateException("Flight " + flightNumber + " is full");
        for (int i = 0; i < totalSeats; i++) {
            if (!seatTaken[i]) {
                seatTaken[i] = true;
                availableSeats--;
                return i + 1;
            }
        }
        throw new IllegalStateException("No seat found");
    }

    public void releaseSeat(int seatNumber) {
        int i = seatNumber - 1;
        if (i >= 0 && i < totalSeats && seatTaken[i]) {
            seatTaken[i] = false;
            availableSeats++;
        }
    }

    @Override
    public String toString() {
        return flightNumber + " (" + origin + " -> " + destination + ")";
    }
}
