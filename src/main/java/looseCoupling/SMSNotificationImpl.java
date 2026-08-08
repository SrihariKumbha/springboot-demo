package looseCoupling;

public class SMSNotificationImpl implements NotificationAdapter{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMSNotificationImpl: sendNotification() called with message: " + message);
    }
}
