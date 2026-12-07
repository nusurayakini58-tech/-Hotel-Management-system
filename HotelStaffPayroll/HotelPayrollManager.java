import java.util.ArrayList;

public class HotelPayrollManager {

    public static void main(String[] args) {

        // Create a collection of HotelStaff objects
        ArrayList<HotelStaff> staffList = new ArrayList<>();

        // Create Permanent Staff
        staffList.add(new PermanentStaff(
                "P001", "John Mensah", "Reception", 3500.00));

        staffList.add(new PermanentStaff(
                "P002", "Mary Asante", "Administration", 4000.00));


        // Create Contract Staff
        staffList.add(new ContractStaff(
                "C001", "David Owusu", "Security", 120.00, 25));

        staffList.add(new ContractStaff(
                "C002", "Sarah Boateng", "Cleaning", 100.00, 20));


        // Create Commission Staff
        staffList.add(new CommissionStaff(
                "S001", "Michael Brown", "Sales", 2000.00, 15000.00, 0.05));

        staffList.add(new CommissionStaff(
                "S002", "Linda Adams", "Marketing", 1800.00, 20000.00, 0.08));


        // Initialize payroll variables
        double totalPayroll = 0;
        double highestSalary = 0;
        HotelStaff highestPaid = null;


        // Display staff details and monthly pay
        System.out.println("========== HOTEL STAFF PAYROLL ==========");

        for (HotelStaff staff : staffList) {

            System.out.println("\n--------------------------------");

            staff.displayStaffDetails();

            double monthlyPay = staff.calculateMonthlyPay();

            System.out.println("Monthly Pay: GHS " + monthlyPay);

            totalPayroll += monthlyPay;


            // Identify highest-paid employee
            if (monthlyPay > highestSalary) {

                highestSalary = monthlyPay;

                highestPaid = staff;
            }
        }


        // Display total monthly payroll
        System.out.println("\n========== PAYROLL SUMMARY ==========");

        System.out.println("Total Number of Employees: " + staffList.size());

        System.out.println("Total Monthly Payroll: GHS " + totalPayroll);


        // Display highest-paid employee
        System.out.println("\n========== HIGHEST PAID EMPLOYEE ==========");

        if (highestPaid != null) {

            highestPaid.displayStaffDetails();

            System.out.println("Highest Monthly Pay: GHS " + highestSalary);
        }
    }
}