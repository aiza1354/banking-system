import java.util.ArrayList;
import java.util.List;

public class FraudDetector {
    public static List<String> checkAccount(Account a) {
        List<String> warnings = new ArrayList<>();
        for (Transaction t : a.getTransactions()) {
            if (t.getAmount() > 10000) {
                warnings.add("SUSPICIOUS ACTIVITY! Transaction over £20,000 has been detected.");
            }
        }

        if (!(a instanceof CurrentAccount) && a.getBalance() < 0) {
            warnings.add("ALERT: Bank details may be compromised as the an account has negative bank balance, although it is not an overdraft account. ");
        }
        return warnings;
    }


}