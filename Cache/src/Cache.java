public class Cache {
    public static void main(String[] args) throws Exception {
        ICache<Integer,Integer> cache = CacheFatory.getCache(CacheType.LFU, 3);

        ICacheListener<Integer,Integer> logger = new CacheEventLogger<>();
        cache.addListner(logger);

        cache.put(1,11);
        cache.put(2,22);
        System.out.println("Cache size ->"+ cache.size());
        cache.get(1);
        cache.get(3);
        cache.put(3,33);
        cache.get(3);
        cache.get(3);
        cache.get(2);
        cache.get(2);
        cache.put(4,44);

        System.out.println("Cache size ->"+ cache.size());
    }
}
