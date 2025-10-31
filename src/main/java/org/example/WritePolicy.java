package org.example;

public interface WritePolicy<K,V> {
    public void write(K key, V value, CacheStorage<K,V> cacheStorage, DBStorage<K,V> dbStorage) throws Exception;
}
