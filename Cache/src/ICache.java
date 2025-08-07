public interface ICache<K,V> {
    public void put(K key, V value);
    public V get(K key);
    public V remove(K key);
    public void clear();
    public void evict();
    public int size();
    public boolean containsKey(K key);
    public void addListner(ICacheListener<K,V> listener);
    public void removeListner(ICacheListener<K,V> listener);
}
