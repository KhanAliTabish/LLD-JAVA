public class CacheFatory {
    public static <K,V> ICache<K,V> getCache(CacheType type, int capacity){
        switch (type) {
            case CacheType.LFU:
                return new LFU<>(capacity);
            case CacheType.LRU:
            default:
                return new LRU<>(capacity);
                
        }
    }
}
