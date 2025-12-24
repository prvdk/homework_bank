public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String accountNumber, Customer owner, double creditLimit) {
        super(accountNumber, owner);
        this.creditLimit = creditLimit;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        // Можно уходить в минус до -creditLimit
        double current = getBalance();
        if (current - amount < -creditLimit) {
            return false;
        }
        // delta отрицательная
        changeBalance(-amount);
        return true;
    }

    @Override
    public String toString() {
        return getAccountTypeName() +
                "{accountNumber='" + getAccountNumber() + '\'' +
                ", balance=" + String.format("%.2f", getBalance()) +
                ", creditLimit=" + String.format("%.2f", creditLimit) +
                ", ownerId=" + getOwner().getId() +
                ", ownerName='" + getOwner().getFullName() + '\'' +
                '}';
    }
}
