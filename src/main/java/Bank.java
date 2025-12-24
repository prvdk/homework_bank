import java.util.ArrayList;

public class Bank {
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Account> accounts = new ArrayList<>();
    private final ArrayList<Transaction> transactions = new ArrayList<>();

    private int nextCustomerId = 1;
    private int nextAccountSequence = 1;

    public Customer createCustomer(String fullName) {
        String name = (fullName == null) ? "" : fullName.trim();
        if (name.isEmpty()) {
            return null;
        }
        Customer customer = new Customer(nextCustomerId++, name);
        customers.add(customer);
        return customer;
    }

    public Account openDebitAccount(Customer owner) {
        if (owner == null) {
            return null;
        }
        String accNo = generateAccountNumber();
        Account account = new DebitAccount(accNo, owner);
        accounts.add(account);
        return account;
    }

    public Account openCreditAccount(Customer owner, double creditLimit) {
        if (owner == null) {
            return null;
        }
        if (creditLimit <= 0) {
            return null;
        }
        String accNo = generateAccountNumber();
        Account account = new CreditAccount(accNo, owner, creditLimit);
        accounts.add(account);
        return account;
    }

    public Account findAccount(String accountNumber) {
        if (accountNumber == null) {
            return null;
        }
        String target = accountNumber.trim();
        if (target.isEmpty()) {
            return null;
        }
        for (Account a : accounts) {
            if (a.getAccountNumber().equalsIgnoreCase(target)) {
                return a;
            }
        }
        return null;
    }

    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.getId() == customerId) {
                return c;
            }
        }
        return null;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        String msg;
        boolean success;

        if (account == null) {
            success = false;
            msg = "Account not found";
        } else if (amount <= 0) {
            success = false;
            msg = "Amount must be > 0";
        } else {
            success = account.deposit(amount);
            msg = success ? "OK" : "Deposit failed";
        }

        transactions.add(new Transaction(
                TransactionType.DEPOSIT,
                amount,
                null,
                (account == null ? null : account.getAccountNumber()),
                success,
                msg
        ));

        return success;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        String msg;
        boolean success;

        if (account == null) {
            success = false;
            msg = "Account not found";
        } else if (amount <= 0) {
            success = false;
            msg = "Amount must be > 0";
        } else {
            success = account.withdraw(amount);
            if (success) {
                msg = "OK";
            } else {
                msg = "Not enough funds / limit exceeded";
            }
        }

        transactions.add(new Transaction(
                TransactionType.WITHDRAW,
                amount,
                (account == null ? null : account.getAccountNumber()),
                null,
                success,
                msg
        ));

        return success;
    }

    public boolean transfer(String from, String to, double amount) {
        Account fromAcc = findAccount(from);
        Account toAcc = findAccount(to);

        String msg;
        boolean success;

        if (fromAcc == null) {
            success = false;
            msg = "From-account not found";
        } else if (toAcc == null) {
            success = false;
            msg = "To-account not found";
        } else if (fromAcc.getAccountNumber().equalsIgnoreCase(toAcc.getAccountNumber())) {
            success = false;
            msg = "Cannot transfer to the same account";
        } else if (amount <= 0) {
            success = false;
            msg = "Amount must be > 0";
        } else {
            success = fromAcc.transfer(toAcc, amount);
            msg = success ? "OK" : "Not enough funds / limit exceeded";
        }

        transactions.add(new Transaction(
                TransactionType.TRANSFER,
                amount,
                (fromAcc == null ? null : fromAcc.getAccountNumber()),
                (toAcc == null ? null : toAcc.getAccountNumber()),
                success,
                msg
        ));

        return success;
    }

    public void printCustomerAccounts(int customerId) {
        Customer customer = findCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found: id=" + customerId);
            return;
        }

        System.out.println("Accounts for customer: " + customer.getFullName() + " (id=" + customer.getId() + ")");
        boolean any = false;
        for (Account a : accounts) {
            if (a.getOwner().getId() == customerId) {
                any = true;
                System.out.println("  - " + a);
            }
        }
        if (!any) {
            System.out.println("  (no accounts)");
        }
    }

    public void printTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("(no transactions)");
            return;
        }
        System.out.println("Transactions:");
        for (Transaction t : transactions) {
            System.out.println("  " + t.formatForPrint());
        }
    }

    public void printReport() {
        int debitCount = 0;
        int creditCount = 0;

        double debitSumBalances = 0.0;
        double creditSumBalances = 0.0;

        for (Account a : accounts) {
            if (a instanceof DebitAccount) {
                debitCount++;
                debitSumBalances += a.getBalance();
            } else if (a instanceof CreditAccount) {
                creditCount++;
                creditSumBalances += a.getBalance();
            }
        }

        int successOps = 0;
        int failedOps = 0;
        for (Transaction t : transactions) {
            if (t.isSuccess()) successOps++;
            else failedOps++;
        }

        System.out.println("=== BANK REPORT ===");
        System.out.println("Customers: " + customers.size());
        System.out.println("Accounts total: " + accounts.size());
        System.out.println("  DebitAccount:  " + debitCount);
        System.out.println("  CreditAccount: " + creditCount);
        System.out.println("Sum balances by type:");
        System.out.println("  DebitAccount:  " + String.format("%.2f", debitSumBalances));
        System.out.println("  CreditAccount: " + String.format("%.2f", creditSumBalances));
        System.out.println("Operations:");
        System.out.println("  Success: " + successOps);
        System.out.println("  Failed:  " + failedOps);
        System.out.println("===================");
    }



    private String generateAccountNumber() {
        // Простой генератор: ACC000001, ACC000002, ...
        String num = String.format("ACC%06d", nextAccountSequence++);
        return num;
    }
}
