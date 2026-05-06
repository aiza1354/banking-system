import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers;
    public Bank() {
        this.customers = new ArrayList<>();
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public Customer findCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public double getTotalAssets() {
        double totalAssets = 0;
        for (Customer c : customers) {
            totalAssets += c.getTotalBalance();
        }
        return totalAssets;
    }
}