package org.example;

public interface CacheStorage<K,V> {
    public V get(K key) throws Exception;
    public void put(K key, V value) throws Exception;
    public void delete(K key) throws Exception;
    public int size();
    public int capacity();
    public boolean containsKey(K key) throws Exception;
}
