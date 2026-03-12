package loosecoupling;

public class AppMain {
    public static void main(String[] args) {
        NotificationService emailService = new EmailNotificationService ();
        UserService userService = new UserService(emailService);
        userService.notifyUser("Order Processed !");
    }
}
