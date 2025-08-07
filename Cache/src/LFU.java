
import java.util.*;

public class LFU<K,V> implements ICache<K,V> {

    private final int capacity;
    private final Map<K,V> cacheMap;
    private final Map<K, Integer> freqMap;
    private final Map<Integer, LinkedHashSet<K>> freqList;
    private int minFreq;
    private final List<ICacheListener<K,V>> listeners;

    public LFU(int capacity){
        this.capacity = capacity;
        this.minFreq = 0;
        this.cacheMap = new HashMap<>();
        this.freqList = new HashMap<>();
        this.freqMap = new HashMap<>();
        this.listeners = new ArrayList<>();
    }

    @Override
    public void put(K key, V value) {
       if(cacheMap.size() == capacity){
            evict();
       }
       if(cacheMap.containsKey(key)){
            cacheMap.put(key, value);
            reOrder(key);
            return;
       }
       cacheMap.put(key, value);
       freqMap.put(key, 1);
       freqList.computeIfAbsent(1, l -> new LinkedHashSet<>()).addFirst(key);
       minFreq =1;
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
         int keyFreq = freqMap.get(key);
         cacheMap.remove(key);
         freqMap.remove(key);
         freqList.get(keyFreq).remove(key);
         notifyEvict(key);
       }
       return value;
    }

    private void reOrder(K key){
        int keyFreq = freqMap.get(key);
        int newFreq = keyFreq+1;
        freqList.get(keyFreq).remove(key);
        freqMap.put(key, newFreq);
        freqList.computeIfAbsent(newFreq, l -> new LinkedHashSet<>()).addFirst(key);

        if(freqList.get(keyFreq).isEmpty()  && keyFreq == minFreq){
            minFreq++;
        }

    }

    @Override
    public void clear() {
        freqList.clear();
        freqMap.clear();
        cacheMap.clear();
        minFreq = 0;
    }

    @Override
    public void evict() {
       LinkedHashSet<K> keys = freqList.get(minFreq);
       if(keys != null && !keys.isEmpty()){
            K evictKey = keys.removeLast();
            freqMap.remove(evictKey);
            cacheMap.remove(evictKey);
            notifyEvict(evictKey);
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
