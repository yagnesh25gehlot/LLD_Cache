package org.example;

import java.util.concurrent.CompletableFuture;

public class WriteThroughPolicy<K,V> implements WritePolicy<K,V>{

    public void write(K key, V value, CacheStorage<K, V> cacheStorage, DBStorage<K,V> dbStorage){

        CompletableFuture<Void> cacheFuture = CompletableFuture.runAsync(()->{

            try{
                cacheStorage.put(key, value);
            }
            catch(Exception e){

            }

        });



        CompletableFuture<Void> dbFuture = CompletableFuture.runAsync(()->{

            try{
                dbStorage.put(key, value);
            }
            catch(Exception e){

            }

        });



        CompletableFuture.allOf(cacheFuture, dbFuture).join();




    }


}
