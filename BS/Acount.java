import java.util.ArrayList;

public class Acount implements AcountService {
    
    private ArrayList<Trasanctions> trasanctions;
    private int balance;

    public Acount() {
        this.trasanctions = new ArrayList<>();
    }

    @Override
    public void deposit(int amount) {
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive");
            }
            balance += amount;
            Trasanctions transaction = new Trasanctions(Type.DEPOSIT, amount, balance);
            trasanctions.add(transaction);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void withdraw(int amount) {

        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdraw amount must be positive");
            }
            if (amount > balance) {
                throw new IllegalArgumentException("Insufficient funds for withdrawal");
            }
            balance -= amount;
            Trasanctions transaction = new Trasanctions(Type.WITHDRAW, amount, balance);
            trasanctions.add(transaction);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void printStatement() {
        System.out.println("DATE\t\t|| TYPE\t\t|| AMOUNT\t|| BALANCE");
        for (int i = trasanctions.size() - 1; i >= 0; i--) {
            Trasanctions t = trasanctions.get(i);
            System.out.printf("%s\t|| %s\t|| %s\t\t|| %d\n", t.getDate(), t.getType(), t.getAmount(), t.getBalancesnapshot());
        }
    }


}