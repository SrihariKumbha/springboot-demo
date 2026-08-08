package in.srihari.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class EmailNotificastionImpl implements NotificationAdapter{
    @Override
    public void sendNotification(String message) {
        System.out.println("EmailNotificationImpl: sendNotification() called with message: " + message);
    }
}
