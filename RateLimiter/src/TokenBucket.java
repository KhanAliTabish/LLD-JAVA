
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucket implements IRateLimitStrategy{
    private final int tokenLimit;
    private final int refillRatePerSecond;
    private final ConcurrentHashMap<String, Bucket> userBucket = new ConcurrentHashMap<>();

    public TokenBucket(int tokenLimit, int refillRatePerSecond){
        this.tokenLimit = tokenLimit;
        this.refillRatePerSecond = refillRatePerSecond;
    }

    @Override
    public boolean allowRequest(String requestId) {
        long now = System.currentTimeMillis();
        userBucket.computeIfAbsent(requestId, k -> new Bucket(tokenLimit));

        Bucket bucket = userBucket.get(requestId);
        synchronized (bucket) {
            int tokensToAdd =((int) (now - bucket.getRefillTime())/1000 )* refillRatePerSecond;
            int bucketTokens = bucket.getToken();
            int tokens = Math.min(tokenLimit,bucketTokens + tokensToAdd);
            bucket.setToken(tokens);
            bucket.setRefillTime(now);
            if(bucket.getToken() >=1){
                bucket.setToken(bucket.getToken() - 1);
                return true;
            }else{
                return false;
            }
        }
        
    }
    
}
