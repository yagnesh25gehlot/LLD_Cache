package org.example;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCache<K, V> implements CacheStorage<K, V> {

    public final Map<K,V> map;
    public final int capacity;

    InMemoryCache(int capacity){
        map = new ConcurrentHashMap<>();
        this.capacity = capacity;
    }


    @Override
    public V get(K key){
        return this.map.get(key);
    }


    @Override
    public void delete(K key){
        map.remove(key);
    }


    @Override
    public void put(K key, V value){
        if(map.size()>=capacity)return;

        map.put(key, value);
    }


    @Override
    public boolean containsKey(K key){
        return map.containsKey(key);
    }



    @Override
    public int size(){
        return map.size();
    }


    @Override
    public int capacity(){
        return this.capacity;
    }





}
