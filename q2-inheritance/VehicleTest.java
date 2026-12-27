// Boansi Prince Agyei
// 22444954
// Q2 - Inheritance
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

                new Trotro("GR-5678-24", 18, 8.0,
                        "Accra - Madina"),

                new Taxi("GR-9012-24", 15.0,
                        true),

                new IntercityBus("GR-3456-24", 40, 25.0,
                        "STC"),

                new VipBus("GR-7890-24", 30, 50.0,
                        "VIP Metro Transit", true)
        };

        for (Vehicle v : vehicles) {

            System.out.println(v.getDetails());

            System.out.printf(
                    "Fare for 20 km: GHS %.2f%n",
                    v.calculateFare(20));

            System.out.println("----------------------");
        }
    }
}
