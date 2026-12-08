public class Agent extends Person {

    public Agent(String id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    public String getRole() { return "Agent"; }
}
