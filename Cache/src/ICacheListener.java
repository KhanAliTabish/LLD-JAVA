public interface ICacheListener<K,V> {
    public void onHit(K key, V value);
    public void onMiss(K key);
    public void onEvict(K key);
    public void onUpdate(K key, V value);
}
