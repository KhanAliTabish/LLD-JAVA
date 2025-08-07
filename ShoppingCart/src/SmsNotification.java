public class SmsNotification implements NotificationObserver {

    @Override
    public void send(User user, String message) {
        String name = user.getName();
        System.out.println("Sending Sms notification to "+name+ "with message"+ message);
    }
    
}
