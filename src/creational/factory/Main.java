package creational.factory;

public class Main {
    static void main() {
        NotificationFactory notificationFactory=new NotificationFactory();
        String userPreference="EMAIL";
        Notification notification= notificationFactory.cerateNotification(userPreference);
        notification.notifyUser();
    }
}
