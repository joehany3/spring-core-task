package weekOne;

public class UserService {
    private NotificationService notificationService;
    private String username;
    private int age;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void notifyUser() {
        String message = "Welcome " + username + ", your age is " + age;
        notificationService.send(message);
    }

}
