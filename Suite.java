public class Suite extends HotelRoom {

    private int numberOfBedrooms;
    private boolean hasKitchen;

    // Constructor
    public Suite(String roomNumber, int floorNumber,
                 double nightlyRate, boolean available,
                 int numberOfBedrooms, boolean hasKitchen) {

        super(roomNumber, floorNumber, nightlyRate, available);

        this.numberOfBedrooms = numberOfBedrooms;
        this.hasKitchen = hasKitchen;
    }

    // Getter methods
    public int getNumberOfBedrooms() {
        return numberOfBedrooms;
    }

    public boolean isHasKitchen() {
        return hasKitchen;
    }

    // Override displayRoomDetails()
    @Override
    public void displayRoomDetails() {

        System.out.println("SUITE ROOM");
        super.displayRoomDetails();

        System.out.println("Number of Bedrooms: " + numberOfBedrooms);
        System.out.println("Has Kitchen: " + (hasKitchen ? "Yes" : "No"));
    }

    // Calculate service charge
    public double calculateServiceCharge() {

        return getNightlyRate() * 0.10;
    }
}