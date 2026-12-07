public class CommissionStaff extends HotelStaff {

    private double basicSalary;
    private double totalSales;
    private double commissionRate;

    // Constructor
    public CommissionStaff(String staffId, String staffName,
                           String department, double basicSalary,
                           double totalSales, double commissionRate) {

        super(staffId, staffName, department);

        this.basicSalary = basicSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    // Calculate monthly pay
    @Override
    public double calculateMonthlyPay() {

        double commission = totalSales * commissionRate;

        return basicSalary + commission;
    }
}