enum RoomType {
    standard,
    junior,
    suite
}

public class Room {
    private int roomID;
    private RoomType roomType;
    private int roomPricePerNight;

    Room(int roomID, RoomType roomType, int roomPricePerNight) {
        this.roomID = roomID;
        this.roomType = roomType;
        this.roomPricePerNight = roomPricePerNight;
    }

    public int getRoomID() {
        return roomID;
    }



    public String getType() {
        return switch (roomType) {
            case standard -> "standard room";
            case junior -> "junior suite";
            case suite -> "master suite";
        };
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public int getRoomPricePerNight() {
        return roomPricePerNight;
    }

}
