package in.srihari.looseCoupling;

import org.springframework.stereotype.Component;

@Component
public class UserService {

    public NotificationAdapter notificationAdapter;

    public UserService(NotificationAdapter notificationAdapter) {
        this.notificationAdapter = notificationAdapter;
    }

    public void setNotificationAdapter(NotificationAdapter notificationAdapter) {
        this.notificationAdapter = notificationAdapter;
    }

    public void notifyUsers(String message) {
        notificationAdapter.sendNotification(message);
    }

    public UserService() {
    }
}