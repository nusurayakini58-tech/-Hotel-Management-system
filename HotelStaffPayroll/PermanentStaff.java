public class PermanentStaff extends HotelStaff {

    private double monthlySalary;

    // Constructor
    public PermanentStaff(String staffId, String staffName,
                          String department, double monthlySalary) {

        super(staffId, staffName, department);

        this.monthlySalary = monthlySalary;
    }

    // Calculate monthly pay
    @Override
    public double calculateMonthlyPay() {
        return monthlySalary;
    }
}