import java.util.concurrent.ConcurrentHashMap;

public class FixedWindow implements IRateLimitStrategy{
    private final int limit;
    private final long windowSizeInSeconds;
    private final ConcurrentHashMap<String, Window> userWindows = new ConcurrentHashMap<>();

    public FixedWindow(int limit,long windowSizeInSeconds){
        this.limit = limit;
        this.windowSizeInSeconds = windowSizeInSeconds;
    }

    @Override
    public boolean allowRequest(String requestId) {
        long now = System.currentTimeMillis();
        userWindows.computeIfAbsent(requestId, k -> new Window());
        Window window = userWindows.get(requestId);

        synchronized (window) {
            long timeInSeconds = (now - window.getStartTime()) /1000;
            if(timeInSeconds > windowSizeInSeconds){
                window.setStartTime(now);
                window.getCount().set(0);
            }
            return window.getCount().incrementAndGet() <= limit;
        }
    }
    
}
