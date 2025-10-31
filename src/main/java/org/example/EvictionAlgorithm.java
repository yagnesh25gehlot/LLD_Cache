package org.example;

public interface EvictionAlgorithm<K> {
    public void keyAccessed(K key);
    public K evictKey();
}
