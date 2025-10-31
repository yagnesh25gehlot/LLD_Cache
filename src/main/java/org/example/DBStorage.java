package org.example;

public interface DBStorage<K,V> {
    public V get(K key) throws Exception;
    public void put(K key, V value) throws Exception;
    public void delete(K key) throws Exception;
}
