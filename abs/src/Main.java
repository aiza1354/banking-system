import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        System.out.println("Welcome to Aiza's Bank!");
        System.out.print("Please enter your full name: ");
        String userName = scanner.nextLine();
        System.out.print("Create a Customer ID: ");
        String userId = scanner.nextLine();
        Customer user = new Customer(userId, userName);
        bank.addCustomer(user);
        createAccount(scanner, user);
        boolean valid = true;
        while (valid) {
            System.out.println("Menu: Please select an option.");
            System.out.println("1. Create another Account.");
            System.out.println("2. Deposit money.");
            System.out.println("3. Withdraw money.");
            System.out.println("4. View statement.");
            System.out.println("5. Check for Fraud!! ");
            System.out.println("6. Exit.");
            int choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1:
                        createAccount(scanner, user);
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        user.getAccounts().getFirst().deposit(depositAmount);
                        System.out.println("Deposit has been Successful!");
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawalAmount = scanner.nextDouble();
                        user.getAccounts().getFirst().withdraw(withdrawalAmount);
                        System.out.println("Withdrawal has been Successful!");
                        break;

                    case 4:
                        System.out.print("Enter the Account Number you want a statement of: ");
                        String searchNum = scanner.nextLine();
                        Account foundAccount = null;
                        for (Account a : user.getAccounts()) {
                            if (a.getAccountNumber().equals(searchNum)) {
                                foundAccount = a;
                                break;
                            }
                        }
                        if (foundAccount != null) {
                            System.out.println("Account has been found.");
                            saveStatementToFile(foundAccount);
                        } else {
                            System.out.println("Error: Account number " + searchNum + " not found.");
                        }
                        break;

                    case 5:
                        List<String> alerts = FraudDetector.checkAccount(user.getAccounts().get(0));
                        if (alerts.isEmpty()) {
                            System.out.println("Account is safe as no fraud has been detected.");
                        } else {
                            for (String s : alerts) System.out.println("FRAUD DETECTED: " + s);
                        }
                        break;

                    case 6:
                        valid = false;
                        System.out.println("You have now exited.");
                        break;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
        scanner.close();
    }

    public static void createAccount(Scanner scanner, Customer user) {
        System.out.print("Enter an account number: ");
        String accountNumber = scanner.nextLine();
        int type = 0;
        while (type != 1 && type != 2) {
            System.out.println("Choose a Type: Press 1 for Savings or 2 for Current");
            if (scanner.hasNextInt()) {
                type = scanner.nextInt();
                scanner.nextLine();

                if (type == 1) {
                    user.addAccount(new SavingsAccount(accountNumber, user.getName(), 0.0, 0.05));
                    System.out.println("Savings Account Created!");
                } else if (type == 2) {
                    user.addAccount(new CurrentAccount(accountNumber, user.getName(), 0.0, 500.0));
                    System.out.println("Current Account Created (Overdraft = £500)");
                } else {
                    System.out.println("Invalid choice. Please press 1 or 2.");
                }
            } else {
                System.out.println("Please enter a number (1 or 2).");
                scanner.nextLine();
            }
        }
    }

    public static void saveStatementToFile(Account account) {
        String fileName = account.getAccountNumber() + ".txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Bank Statement:");
            writer.write("\n" + "Account Holder: " + account.getHolderName() + "\n");
            writer.write("Account Number: " + account.getAccountNumber() + "\n");

            for (Transaction t : account.getTransactions()) {
                writer.write(t.toString());
            }

            writer.write("\n" + "Final Balance: £" + account.getBalance());

            writer.close();
            System.out.println("Statement successfully saved to: " + fileName);

        } catch (IOException e) {
            System.out.println("An error occurred during saving the file: " + e.getMessage());
        }
    }
}
