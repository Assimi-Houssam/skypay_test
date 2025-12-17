import java.util.Date;
import java.text.SimpleDateFormat;

public class Booking {
    private int userID;
    private int userBalance;
    private int roomID;
    private Date checkInDate;
    private Date checkOutDate;

    Booking(int userID, int roomID, Date checkInDate, Date checkOutDate) {
        this.userID = userID;
        this.roomID = roomID;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }
    public Date getCheckInDate() {
        return checkInDate;
    }
    public Date getCheckOutDate() {
        return checkOutDate;
    }
    public int getRoomID() {
        return roomID;
    }
    public int getUserID() {
        return userID;
    }
    public int getUserBalance() {
        return userBalance;
    }

    public void setUserBalance(int balance) {
        this.userBalance = balance;
    }

    public String getCheckInDateString() {
        SimpleDateFormat fmt = new SimpleDateFormat("dd/M/yyyy");
        return fmt.format(checkInDate);
    }
    public String getCheckOutDateString() {
        SimpleDateFormat fmt = new SimpleDateFormat("dd/M/yyyy");
        return fmt.format(checkOutDate);
    }

    public boolean IsDateOverlap(Date CheckIn, Date CheckOut) {
            if ( CheckIn.before(this.checkOutDate) && CheckOut.after(this.checkInDate) ) {
            return true; 
        }
        return false; 
    }
}
