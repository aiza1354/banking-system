public class CurrentAccount extends Account{
    private double overDraftLimit;
    public CurrentAccount(String accountNumber, String holderName, double balance, double overDraftLimit) {
        super(accountNumber, holderName, balance);
        this.overDraftLimit = overDraftLimit;
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= 0){
            throw new IllegalStateException("Please enter a deposit amount that is positive.");
        } if (amount > (getBalance() + overDraftLimit)) {
            throw new IllegalStateException("Exceeded");
        }
        this.balance -= amount;

    }

}
