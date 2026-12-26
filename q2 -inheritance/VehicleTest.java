
// Acheampong Prince Ryan   22455191   Q2

public class VehicleTest {

    public static void main(String[] args) {

        // Create one of each vehicle
        Vehicle[] vehicles = {

                new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),

                new Taxi("GT-5678-24", 10.00, true),

                new IntercityBus("AS-2345-24", 50, 20.00, "STC"),

                new VipBus("VIP-7890-24", 30, 50.00, "VIP Jeoun", true)

        };

        // Display details and fares

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }

    }
}
