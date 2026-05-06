import java.time.LocalDateTime;

public class Transaction {
    private String type;
    private double amount;
    private LocalDateTime timeStamp;
    public Transaction(String type, double amount){
        this.type = type;
        this.amount = amount;
        this.timeStamp = LocalDateTime.now();
    }
    public double getAmount() {
        return amount;
    }

    @Override
    public String toString(){
        return timeStamp + ", " + type + ", £" + amount;
    }

}
