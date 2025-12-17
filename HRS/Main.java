import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Service service = new Service();


        service.setRoom(1, RoomType.standard, 1000);
        service.setRoom(2, RoomType.junior, 2000);
        service.setRoom(3, RoomType.suite, 3000);
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        // As of JDK version 1.1, replaced by Calendar.set(year + 1900, month, date) or GregorianCalendar(year + 1900, month, date). "from doc"
        service.bookRoom(1, 2, new Date(2026 - 1900, 5, 30), new Date(2026 - 1900, 6, 7));
        service.bookRoom(1, 2, new Date(2026 - 1900, 6, 7), new Date(2026 - 1900, 6, 30));
        service.bookRoom(1, 1, new Date(2026 - 1900, 6, 7), new Date(2026 - 1900, 6, 8));
        service.bookRoom(2, 3, new Date(2026 - 1900, 6, 7), new Date(2026 - 1900, 6, 30));
        service.setRoom(1, RoomType.suite, 10000);
        
        System.out.println("\n-----------------\n");
        
        service.printAll();
        service.printAllUsers();
    }
}