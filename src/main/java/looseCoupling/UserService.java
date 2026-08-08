package looseCoupling;

public class UserService {

    private final NotificationAdapter notificationAdapter;

    public UserService(NotificationAdapter notificationAdapter) {
        this.notificationAdapter = notificationAdapter;
    }

    public void notifyUsers(String message) {
        notificationAdapter.sendNotification(message);
    }
}
