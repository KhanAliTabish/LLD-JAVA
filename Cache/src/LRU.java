
import java.util.*;

public class LRU<K,V> implements ICache<K,V> {

    private final int capacity;
    private final Map<K,V> cacheMap;
    private final LinkedHashSet<K> order;
    private final List<ICacheListener<K,V>> listeners;

    public LRU(int capacity){
        this.capacity = capacity;
        this.cacheMap = new HashMap<>();
        this.order = new LinkedHashSet<>();
        this.listeners = new ArrayList<>();
    }

    @Override
    public void put(K key, V value) {
       if(cacheMap.size() == capacity){
            evict();
       }
       cacheMap.put(key, value);
       reOrder(key);
       notifyUpdate(key, value);
    }

    

    @Override
    public V get(K key) {
        V value = null;
        if(cacheMap.containsKey(key)){
            value = cacheMap.get(key);
            reOrder(key);
            notifyHit(key, value);
        }else{
            notifyMiss(key);
        }
        return value;
    }

    @Override
    public V remove(K key) {
        V value = null;
        if(cacheMap.containsKey(key)){
            value = cacheMap.get(key);
            cacheMap.remove(key);
            order.remove(key);
            notifyEvict(key);
        }
        return value;
    }

    private void reOrder(K key){
        if(order.contains(key))
            order.remove(key);
        order.addFirst(key);
    }

    @Override
    public void clear() {
        order.clear();
        cacheMap.clear();
    }

    @Override
    public void evict() {
        if(!order.isEmpty()){
            K key = order.removeLast();
            cacheMap.remove(key);
            notifyEvict(key);
        }
    }

    @Override
    public int size() {
        return this.cacheMap.size();
    }

    @Override
    public boolean containsKey(K key) {
        return this.cacheMap.containsKey(key);
    }

    @Override
    public void addListner(ICacheListener<K, V> listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListner(ICacheListener<K, V> listener) {
        listeners.remove(listener);
    }

    private void notifyHit(K key, V value) {
        for (ICacheListener<K, V> l : listeners) l.onHit(key, value);
    }
    private void notifyMiss(K key) {
        for (ICacheListener<K, V> l : listeners) l.onMiss(key);
    }
    private void notifyEvict(K key) {
        for (ICacheListener<K, V> l : listeners) l.onEvict(key);
    }

     private void notifyUpdate(K key, V value) {
        for (ICacheListener<K, V> l : listeners) l.onUpdate(key, value);
    }
    
}
