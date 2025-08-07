public class NotificationFactory {
    private static NotificationFactory instance;
    private NotificationObserver email = new EmailNotification();
    private NotificationObserver sms = new SmsNotification();
    public static NotificationFactory getInstance(){
        if(instance == null){
            instance = new NotificationFactory();
        }
        return instance;
    }

    public void sendNotification(User user,String message){
       email.send(user, message);
       sms.send(user, message);
    }
}
