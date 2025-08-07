public class CacheEventLogger<K,V> implements ICacheListener<K,V> {

    @Override
    public void onHit(K key, V value) {
        System.out.println("Cache hit: key -> "+ key.toString()+" value -> "+ value.toString());
    }

    @Override
    public void onMiss(K key) {
        System.out.println("Cache miss: key -> "+ key.toString());
    }

    @Override
    public void onEvict(K key) {
        System.out.println("Cache evict: key -> "+ key.toString());
    }

     @Override
    public void onUpdate(K key, V value) {
        System.out.println("Cache updated: key -> "+ key.toString()+" value -> "+ value.toString());
    }
    
}
