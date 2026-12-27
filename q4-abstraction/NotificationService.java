// Boansi Prince Agyei
// 22444954
// Q4 - Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0.0;

        for (Notification n : notifications) {

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        for (Notification n : notifications) {

            if (n.isValidRecipient() && n instanceof Schedulable s) {

                System.out.println(
                        n.getChannel() + ": " + s.schedule(dateTime));
            }
        }
    }
}
