package in.srihari.tightCoupling;

public class UserService {
    private final NotificationService notificationService=new NotificationService();

    public void notifying(String message){
        notificationService.sendNotification(message);

    }
}
