import java.util.ArrayList;

public class Customer {
    private String customerId;
    private String name;
    private ArrayList<Account> accounts;
    public Customer (String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }
    public void addAccount(Account a){
        accounts.add(a);
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public String getCustomerId(){
        return customerId;
    }

    public String getCustomerName(){
        return name;
    }

    public double getTotalBalance(){
        double total = 0;
        for (Account a: accounts){
            total += a.getBalance();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
