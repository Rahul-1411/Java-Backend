package coupling;

public class AppMain {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.notifyuser("Order Placed ! ");
    }
}
