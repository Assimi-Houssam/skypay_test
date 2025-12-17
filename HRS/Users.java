import java.util.Date;


public class Users {
    private int userID;
    private int balance;

    Users(int userID, int balance) {
        this.userID = userID;
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }
    public int getUserID() {
        return userID;
    }

    public void ReduceBalance(int amountpernight, Date startdate, Date enddate) {

        if ( amountpernight < 0 ) {
            throw new IllegalArgumentException("Amount to deduct cannot be negative");
        }
        if (startdate == null || enddate == null) throw new IllegalArgumentException("Dates required");
        int amount = amountpernight * ( (int)((enddate.getTime() - startdate.getTime()) / (1000 * 60 * 60 * 24)) );
        if ( amount > balance ) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
    }
}
