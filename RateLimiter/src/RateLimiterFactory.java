public class RateLimiterFactory {
    public enum RateLimiterType{
        FIXED_WINDOW,TOKEN_BUCKET
    }

    public static IRateLimitStrategy getRateLimiter(RateLimiterType type, int limit, int refillRatePerSecond, long windowsize){
        switch (type) {
            case RateLimiterType.TOKEN_BUCKET: return  new TokenBucket(limit, refillRatePerSecond);
            case RateLimiterType.FIXED_WINDOW: 
            default:
               return new FixedWindow(limit,windowsize);
        }
    }
}
