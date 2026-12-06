
public class Passenger extends Person {
    private String passportNumber;

    public Passenger(String id, String name, String phone, String passportNumber) {
        super(id, name, phone);
        setPassportNumber(passportNumber);
    }

    public String getPassportNumber() { return passportNumber; }

    public void setPassportNumber(String passportNumber) {
        if (passportNumber == null || passportNumber.trim().isEmpty())
            throw new IllegalArgumentException("Passport number cannot be empty");
        this.passportNumber = passportNumber.trim().toUpperCase();
    }

    @Override
    public String getRole() { return "Passenger"; }
}
