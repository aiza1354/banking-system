import java.util.ArrayList;

public class Account {
    protected double balance;
    private java.util.ArrayList<Transaction> transactions = new java.util.ArrayList<>();
    private String accountNumber;
    private String holderName;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Please enter a deposit amount that is positive.");
        }
        this.balance += amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalStateException("Please enter a deposit amount that is positive.");
        } else if (amount > balance) {
            throw new IllegalStateException("You do not have enough money in your bank account to withdraw.");
        }
        this.balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount));
    }

    public void printStatement() {
        System.out.println("Statement for Account: " + accountNumber);
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
        System.out.println("Final Balance: £" + balance);
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }


    @Override
    public String toString() {
        return "Account Number: " + getAccountNumber() + ", Name: " + holderName + ", Balance: " + getBalance();
    }

    public java.util.ArrayList<Transaction> getTranscations() {
        return transactions;
    }
}
