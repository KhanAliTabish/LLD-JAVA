public class AdminNotifier implements INotificationObserver{

    @Override
    public void notifyLowSeats(Show show) {
        System.out.println("[Admin Notification] Low seats for show: " + show.getName());
    }
    
}
