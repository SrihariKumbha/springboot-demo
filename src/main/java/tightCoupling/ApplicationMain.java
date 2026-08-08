package tightCoupling;

public class ApplicationMain {
    public static void main(String[] args) {
        String message = "Hello, this is a notification!";
        UserService userService = new UserService();
        userService.notifying(message);
    }
}
