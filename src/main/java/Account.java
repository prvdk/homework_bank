public abstract class Account {
    private final String accountNumber;
    private double balance;
    private final Customer owner;

    protected Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(Account to, double amount) {
        if (to == null) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (!this.withdraw(amount)) {
            return false;
        }
        boolean deposited = to.deposit(amount);
        if (!deposited) {
            // откат
            this.deposit(amount);
            return false;
        }
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public String getAccountTypeName() {
        return this.getClass().getSimpleName();
    }

    // Защищённый хелпер для наследников (например CreditAccount),
    // чтобы не нарушать требование private полей.
    protected boolean changeBalance(double delta) {
        double newBalance = balance + delta;
        balance = newBalance;
        return true;
    }

    @Override
    public String toString() {
        return getAccountTypeName() +
                "{accountNumber='" + accountNumber + '\'' +
                ", balance=" + String.format("%.2f", balance) +
                ", ownerId=" + owner.getId() +
                ", ownerName='" + owner.getFullName() + '\'' +
                '}';
    }
}
