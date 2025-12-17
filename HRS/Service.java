import java.util.ArrayList;
import java.util.Date;

public class Service {
    ArrayList<Room> rooms;
    ArrayList<Users> users;
    ArrayList<Booking> bookings;


    public Service() {
        this.rooms = new ArrayList<>();
        this.users = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {

        try {

            if (roomType != RoomType.standard &&
                    roomType != RoomType.junior &&
                    roomType != RoomType.suite) {
                throw new IllegalArgumentException("Invalid room type");
            }
            if (roomNumber <= 0 || roomPricePerNight <= 0) {
                throw new IllegalArgumentException("Room number and price must be positive");
            }
            for (Room r : rooms) {
                if (r.getRoomID() == roomNumber ||
                        (r.getRoomType() == roomType && r.getRoomPricePerNight() == roomPricePerNight)) {
                    throw new IllegalArgumentException("Room number already exists or duplicate room");
                }
            }
            Room room = new Room(roomNumber, roomType, roomPricePerNight);
            rooms.add(room);
        } catch (IllegalArgumentException e) {
            System.out.println("Setting room failed: " + e.getMessage());
        }
    }

    void setUser(int userId, int balance) {
        try {

            if (userId <= 0 || balance < 0) {
                throw new IllegalArgumentException("User ID must be positive and balance non-negative");
            }
            for (Users u : users) {
                if (u.getUserID() == userId) {
                    throw new IllegalArgumentException("User ID already exists");
                }
            }
            Users user = new Users(userId, balance);
            users.add(user);
        } catch (IllegalArgumentException e) {
            System.out.println("Setting user failed: " + e.getMessage());
        }
    }

    void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {

        try {

            for (Users u : users) {
                if (u.getUserID() == userId) {
                    for (Room r : rooms) {
                        if (r.getRoomID() == roomNumber) {
                            if (u.getBalance() < r.getRoomPricePerNight()) {
                                throw new IllegalArgumentException("Insufficient balance");
                            }
                            if (checkOut.before(checkIn) || checkIn.equals(checkOut)) {
                                throw new IllegalArgumentException("Invalid check-in/check-out dates");
                            }
                            for (Booking b : bookings) {
                                if (b.getRoomID() == roomNumber) {
                                    if (b.IsDateOverlap(checkIn, checkOut)) {
                                        throw new IllegalArgumentException(
                                                "Room is already booked for the selected dates");
                                    }
                                }
                            }
                            Booking booked = new Booking(userId, roomNumber, checkIn, checkOut);
                            u.ReduceBalance(r.getRoomPricePerNight(), checkIn, checkOut);
                            booked.setUserBalance(u.getBalance());
                            bookings.add(booked);
                        }
                    }
                    throw new IllegalArgumentException("Room number does not exist");
                }
            }
            throw new IllegalArgumentException("User ID does not exist");
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

    }

    void printAll() {

        System.out.println("printing all rooms:");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            Room r = rooms.get(i);
            System.out.println("-Room ID: " + r.getRoomID() + ", Type: " + r.getType() + ", Price per night: "
                    + r.getRoomPricePerNight());
        }
        System.out.println("printing all Booking:");
        for (int i = bookings.size() - 1; i >= 0; i--) {
            Booking b = bookings.get(i);
            System.out.println("-Booking User ID: " + b.getUserID() + " User Balance when booking was done: "
                    + b.getUserBalance() + ", Room ID: " + b.getRoomID() + ", Check-in: " + b.getCheckInDateString()
                    + ", Check-out: " + b.getCheckOutDateString());
        }
    }

    void printAllUsers() {
        System.out.println("printing all users:");
        for (int i = users.size() - 1; i >= 0; i--) {
            Users u = users.get(i);
            System.out.println("-User ID: " + u.getUserID() + ", Balance: " + u.getBalance());
        }
    }
}
