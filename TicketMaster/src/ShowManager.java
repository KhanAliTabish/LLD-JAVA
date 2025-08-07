
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShowManager {
    private static volatile  ShowManager instance;
    private final Map<String, Show> shows = new HashMap<>();
    private final List<INotificationObserver> observers = new ArrayList<>();

    private ShowManager() {}

    public static ShowManager getInstance(){
        if (instance == null) {
            synchronized (ShowManager.class) {
                if (instance == null) {
                    instance = new ShowManager();
                }
            }
        }
        return instance;
    }

    public void addShow(Show show) {
        shows.put(show.getId(), show);
    }
    public Show getShow(String id) {
        return shows.get(id);
    }

    public void addObserver(INotificationObserver observer) {
        observers.add(observer);
    }
    public void notifyObservers(Show show) {
        long available = show.getHall().getSeats().stream().filter(s -> !s.isBooked()).count();
        if(available < 3){
            for(INotificationObserver observer: observers){
                observer.notifyLowSeats(show);
            }
        }
       
    }

}
