public class HotelManagementApp {

    public static void main(String[] args) {

        // Create two Standard Rooms
        StandardRoom room1 = new StandardRoom(
                "SR101", 1, 300.00, true, "Single", true);

        StandardRoom room2 = new StandardRoom(
                "SR102", 1, 400.00, true, "Double", false);


        // Create two Suites
        Suite suite1 = new Suite(
                "SU201", 2, 1000.00, true, 2, true);

        Suite suite2 = new Suite(
                "SU202", 2, 1500.00, true, 3, true);


        // Display details of all rooms
        System.out.println("========== HOTEL ROOM DETAILS ==========");

        room1.displayRoomDetails();
        System.out.println();

        room2.displayRoomDetails();
        System.out.println();

        suite1.displayRoomDetails();
        System.out.println();

        suite2.displayRoomDetails();
        System.out.println();


        // Calculate accommodation costs
        System.out.println("========== BOOKING COSTS ==========");

        System.out.println("Room SR101 for 3 nights: GHS "
                + room1.calculateBookingCost(3));

        System.out.println("Room SR102 for 5 nights: GHS "
                + room2.calculateBookingCost(5));

        System.out.println("Suite SU201 for 2 nights: GHS "
                + suite1.calculateBookingCost(2));

        System.out.println("Suite SU202 for 4 nights: GHS "
                + suite2.calculateBookingCost(4));


        // Calculate service charges for suites
        System.out.println("\n========== SUITE SERVICE CHARGES ==========");

        System.out.println("Suite SU201 Service Charge: GHS "
                + suite1.calculateServiceCharge());

        System.out.println("Suite SU202 Service Charge: GHS "
                + suite2.calculateServiceCharge());


        // Update room availability after booking
        System.out.println("\n========== ROOM BOOKINGS ==========");

        if (room1.isAvailable()) {
            System.out.println("Room SR101 booked successfully.");
            room1.setAvailability(false);
        } else {
            System.out.println("Room SR101 is unavailable.");
        }

        if (suite1.isAvailable()) {
            System.out.println("Suite SU201 booked successfully.");
            suite1.setAvailability(false);
        } else {
            System.out.println("Suite SU201 is unavailable.");
        }


        // Attempt to book an unavailable room
        System.out.println("\n========== UNAVAILABLE ROOM TEST ==========");

        if (room1.isAvailable()) {
            System.out.println("Room SR101 booked successfully.");
            room1.setAvailability(false);
        } else {
            System.out.println("Booking failed! Room SR101 is already booked.");
        }


        // Display updated availability
        System.out.println("\n========== UPDATED ROOM AVAILABILITY ==========");

        System.out.println("Room SR101 Available: " + room1.isAvailable());

        System.out.println("Room SR102 Available: " + room2.isAvailable());

        System.out.println("Suite SU201 Available: " + suite1.isAvailable());

        System.out.println("Suite SU202 Available: " + suite2.isAvailable());
    }
}