
public abstract class Person {
    private String id;
    private String name;
    private String phone;

    public Person(String id, String name, String phone) {
        setId(id);
        setName(name);
        setPhone(phone);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("ID cannot be empty");
        this.id = id.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{7,15}"))
            throw new IllegalArgumentException("Phone must be 7-15 digits");
        this.phone = phone;
    }

    // Abstract method - every subclass must implement it
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + id + ")";
    }
}
