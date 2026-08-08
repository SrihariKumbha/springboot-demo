package looseCoupling;

public class AuthNotifications implements NotificationAdapter{
    @Override
    public void sendNotification(String message) {
        System.out.println("AuthNotifications: sendNotification() called with message: " + message);
    }
}
