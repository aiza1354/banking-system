public class SavingsAccount extends Account{
    private double interestRate;
    public SavingsAccount(String accountNumber, String holderName, double balance, double v) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    public void addInterest(){
        double interest = getBalance() * interestRate;
        if (interest > 0) {
            try {
                deposit(interest);
                System.out.println("Interest has been added: £" + interest);
            } catch (Exception e) {
                System.out.println("Could not add the interest: " + e.getMessage());
            }
        } else {
            System.out.println("No interest has been earned as the rate/balance is = 0.");
        }
    }




}
