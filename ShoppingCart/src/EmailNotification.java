public class EmailNotification implements NotificationObserver {

    @Override
    public void send(User user, String message) {
        String name = user.getName();
        System.out.println("Sending email notification to "+name+ "with message"+ message);
    }
    
}
