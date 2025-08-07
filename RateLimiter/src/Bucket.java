
import java.util.concurrent.atomic.AtomicInteger;

public class Bucket {
    private final AtomicInteger token = new AtomicInteger(0);
    private long refillTime;

    public Bucket(int tokens){
        this.refillTime = System.currentTimeMillis();
        token.set(tokens);
    }

    public int getToken() {
      return this.token.get();
    }
    public void setToken(int value) {
      this.token.set(value);
    }

    public long getRefillTime() {
      return this.refillTime;
    }
    public void setRefillTime(long value) {
      this.refillTime = value;
    }
}
