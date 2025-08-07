public interface IRateLimitStrategy {
    public boolean allowRequest(String requestId);
}
