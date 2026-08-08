package in.srihari.looseCoupling;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserService {

    public NotificationAdapter notificationAdapter;

    @Autowired
    public UserService(@Qualifier("emailNotificastionImpl") NotificationAdapter notificationAdapter) {
        this.notificationAdapter = notificationAdapter;
    }

    public void setNotificationAdapter(NotificationAdapter notificationAdapter) {
        this.notificationAdapter = notificationAdapter;
    }

    public void notifyUsers(String message) {
        notificationAdapter.sendNotification(message);
    }

    //if u have more than 1 constrcutor, we need to add autowire, since spring doesn't know what to inject

    public UserService() {
    }
}