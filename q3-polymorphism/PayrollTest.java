// Boansi Prince Agyei
// 22444954
// Q3 -  Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Nkansah Lilwin", "EMP001", 5000),

                new HourlyEmployee("Kwaku Manu", "EMP002",
                        20, 170),

                new CommissionEmployee("Akosua Boateng", "EMP003", 2000, 10000, 0.05),

                new Intern("Kofi Asare", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("==============================");

        for (Employee e : staff) {

            System.out.println(e);
        }

        System.out.println("\nTotal Payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("\nBONUS CALCULATIONS");

        System.out.printf("10%% Bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1]));

        System.out.printf("15%% Bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee e : staff) {

            Payroll.describe(e);
        }
    }
}
