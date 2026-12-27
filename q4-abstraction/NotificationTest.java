// Boansi Prince Agyei
// 22444954
// Q4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "A".repeat(161);

        SmsNotification sms = new SmsNotification(
                "0241234567", longMessage);

        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is ready.");

        PushNotification push = new PushNotification(
                "tok_1234567890",
                "You have a new faculty announcement.");

        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This message has an invalid recipient.");

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println("NOTIFICATION RESULTS");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        System.out.println("\nSCHEDULED NOTIFICATIONS");

        service.scheduleAll("2026-12-28 09:00");
    }
}
