
public class Main {
    public static void main(String[] args) {
            AcountService account = new Acount();
            account.deposit(1000);
            account.deposit(2000);
            account.withdraw(500);
            account.printStatement();

    }
}
