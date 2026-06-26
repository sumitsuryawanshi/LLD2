package creational.factory;

public class NotificationFactory {
    public Notification cerateNotification(String channel){
        if(channel==null || channel.isEmpty()){
            return null;
        }

        switch (channel.toUpperCase()){
            case "SMS":
                return new SMSNotification();
            case "EMAIL":
                return new EmailNotification();
            case "PUSH":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Unknown notification channel");
        }
    }
}
