public abstract class HotelStaff {

    // Protected fields
    protected String staffId;
    protected String staffName;
    protected String department;

    // Three-argument constructor
    public HotelStaff(String staffId, String staffName, String department) {

        this.staffId = staffId;
        this.staffName = staffName;
        this.department = department;
    }

    // Abstract method to calculate monthly pay
    public abstract double calculateMonthlyPay();

    // Display staff details
    public void displayStaffDetails() {

        System.out.println("Staff ID: " + staffId);
        System.out.println("Staff Name: " + staffName);
        System.out.println("Department: " + department);
    }
}