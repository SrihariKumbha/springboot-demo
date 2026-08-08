package in.srihari.looseCoupling;

public class ApplicationMain {
    public static void main(String[] args) {
        String message = "Hello, this is a notification!";
        if(args.equals("email")){
            NotificationAdapter notificationAdapter = new EmailNotificastionImpl();
            //contructor injection
            UserService userService = new UserService(notificationAdapter);
            userService.notifyUsers(message);
        } else if(args.equals("sms")){
            NotificationAdapter notificationAdapter = new SMSNotificationImpl();
            UserService userService = new UserService(notificationAdapter);
            userService.notifyUsers(message);
        } else if(args.equals("auth")){
            NotificationAdapter notificationAdapter = new AuthNotifications();
            UserService userService = new UserService(notificationAdapter);
            userService.notifyUsers(message);
        } else {
            System.out.println("Invalid argument. Please provide 'email', 'sms', or 'auth'.");
        }

        //field injection
        UserService userService = new UserService();
        userService.notificationAdapter=new EmailNotificastionImpl();
        userService.notifyUsers(message);


        //setter Injection using setter method
        UserService userService2 = new UserService();
        userService2.setNotificationAdapter(new EmailNotificastionImpl());
        userService2.notifyUsers(message);



    }
}
