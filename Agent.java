public class Agent extends Person {
    private String counter;

    public Agent(String id, String name, String phone, String counter) {
        super(id, name, phone);
        this.counter = counter;
    }

    public String getCounter() { return counter; }
    public void setCounter(String counter) { this.counter = counter; }

    @Override
    public String getRole() { return "Agent"; }
}
