public class StandardRoom extends HotelRoom {

    private String bedType;
    private boolean hasBalcony;

    // Constructor
    public StandardRoom(String roomNumber, int floorNumber,
                        double nightlyRate, boolean available,
                        String bedType, boolean hasBalcony) {

        super(roomNumber, floorNumber, nightlyRate, available);

        this.bedType = bedType;
        this.hasBalcony = hasBalcony;
    }

    // Getter methods
    public String getBedType() {
        return bedType;
    }

    public boolean isHasBalcony() {
        return hasBalcony;
    }

    // Override displayRoomDetails()
    @Override
    public void displayRoomDetails() {

        System.out.println("STANDARD ROOM");
        super.displayRoomDetails();

        System.out.println("Bed Type: " + bedType);
        System.out.println("Has Balcony: " + (hasBalcony ? "Yes" : "No"));
    }
}