
import java.util.concurrent.atomic.AtomicInteger;

public class Window {
    private long startTime;
    private final AtomicInteger count;

    public Window(){
        this.startTime = System.currentTimeMillis();
        this.count = new AtomicInteger(0);
    }

    public AtomicInteger getCount() {
      return this.count;
    }
    public void setCount(int value) {
      this.count.set(value);
    }
    

    public long getStartTime() {
      return this.startTime;
    }
    
    public void setStartTime(long value) {
      this.startTime = value;
    }
}
