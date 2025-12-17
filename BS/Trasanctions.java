import java.text.SimpleDateFormat;
import java.util.Date;


enum Type {
    DEPOSIT, WITHDRAW
}


public class Trasanctions {
    private final Type type;
    private final int amount;
    private final Date date;
    private int balancesnapshot;

    Trasanctions(Type type, int amount , int balancesnapshot) {
        this.type = type;
        this.amount = amount;
        this.date = new Date();
        this.balancesnapshot = balancesnapshot;
    }

    public String getType() {
        if (type == Type.DEPOSIT) {
            return "DEPOSIT";
        } else {
            return "WITHDRAW";
        }
    }

    public String getAmount() {
        if(type == Type.WITHDRAW) {
            return "-" + String.valueOf(amount);
        }
        return String.valueOf(amount);
    }

    public String getDate() {
        SimpleDateFormat fmt = new SimpleDateFormat("dd/M/yyyy");
        return fmt.format(date);
    }
    public int getBalancesnapshot() {
        return balancesnapshot;
    }

}