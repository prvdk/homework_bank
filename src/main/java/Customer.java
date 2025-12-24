public class Customer {
    private final int id;
    private final String fullName;

    public Customer(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", fullName='" + fullName + "'}";
    }
}
