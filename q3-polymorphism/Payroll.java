// Boansi Prince Agyei
// 22444954
// Q3 - Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {

        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {

        return e.calculatePay() * percent / 100;
    }

    public static void describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            System.out.println(e.getName() + " worked " + hourly.getHoursWorked() + " hours.");

        } else if (e instanceof CommissionEmployee commission) {

            System.out.println(e.getName() + " made sales worth GHS " + commission.getSalesTotal() + ".");

        } else {

            System.out.println(e.getName() + " is on a fixed amount.");
        }
    }
}
