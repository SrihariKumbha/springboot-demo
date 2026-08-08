package in.srihari.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class AuthNotifications implements NotificationAdapter{
    @Override
    public void sendNotification(String message) {
        System.out.println("AuthNotifications: sendNotification() called with message: " + message);
    }
}
