import java.util.UUID;

public class RateLimiter {
    public static void main(String[] args) throws Exception {
        IRateLimitStrategy rl = RateLimiterFactory.getRateLimiter(RateLimiterFactory.RateLimiterType.TOKEN_BUCKET, 5,2,5);
        String requestId = UUID.randomUUID().toString();
        
        Runnable task = () -> {
            boolean allowed = rl.allowRequest(requestId);
            if(allowed){
                System.out.println("Request allowed!");
            }else{
                System.out.println("Too many requests errorCode: 429");
            }
        };
        // Run 10 concurrent threads
        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(task, "Thread-" + i);
            thread.start();
        }   
    }
}
