public class UserService {

    private NotificationService notificationService;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void registerUser(String name) {
        System.out.println("User Registered: " + name);
        notificationService.sendNotification("Welcome " + name);
    }
}