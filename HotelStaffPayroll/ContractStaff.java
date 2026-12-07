public class ContractStaff extends HotelStaff {

    private double dailyRate;
    private int daysWorked;

    // Constructor
    public ContractStaff(String staffId, String staffName,
                         String department, double dailyRate,
                         int daysWorked) {

        super(staffId, staffName, department);

        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    // Calculate monthly pay
    @Override
    public double calculateMonthlyPay() {
        return dailyRate * daysWorked;
    }
}