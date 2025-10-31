package org.example;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DBStorageImp<K, V> implements DBStorage<K,V> {

    public final Map<K,V> map;

    DBStorageImp(){
        map = new ConcurrentHashMap<>();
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
        map.put(key, value);
    }


}
