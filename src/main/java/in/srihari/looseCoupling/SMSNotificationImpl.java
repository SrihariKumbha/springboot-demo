package in.srihari.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class SMSNotificationImpl implements NotificationAdapter{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMSNotificationImpl: sendNotification() called with message: " + message);
    }
}
