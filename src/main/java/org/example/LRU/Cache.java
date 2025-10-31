package org.example.LRU;

import org.example.*;

import java.util.concurrent.CompletableFuture;


public class Cache<K, V> {
    DBStorage<K,V> dbStorage;
    CacheStorage<K,V> cacheStorage;
    WritePolicy<K,V> writePolicy;
    EvictionAlgorithm<K> evictionAlgorithm;
    KeyBasedExecutor keyBasedExecutor;


    public Cache(DBStorage<K,V> dbStorage, CacheStorage<K,V> cacheStorage, WritePolicy<K,V> writePolicy,
    EvictionAlgorithm<K> evictionAlgorithm, int cnt){
        this.cacheStorage = cacheStorage;
        this.dbStorage = dbStorage;
        this.evictionAlgorithm = evictionAlgorithm;
        this.writePolicy = writePolicy;
        this.keyBasedExecutor = new KeyBasedExecutor(cnt);
    }


    public CompletableFuture<V> accessKey(K key){
        return keyBasedExecutor.execute(key,()->{
            try{
                if(cacheStorage.containsKey(key)){
                    V value =  cacheStorage.get(key);
                    evictionAlgorithm.keyAccessed(key);
                    return value;
                }
                else{
                    return null;
                }
            }
            catch(Exception ignored){

            }
            return null;
        });
    }


    public CompletableFuture<Void> put(K key, V value){
         return  keyBasedExecutor.execute(key, ()->{
             if(cacheStorage.capacity()>= cacheStorage.size()){
                 evictionAlgorithm.evictKey();
             }
             try {
                 evictionAlgorithm.keyAccessed(key);
                 writePolicy.write(key, value, cacheStorage, dbStorage);
             } catch (Exception e) {
                 throw new RuntimeException(e);
             }
             return null;
         });
    }









}
