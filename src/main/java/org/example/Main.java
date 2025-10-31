package org.example;

import org.example.LRU.Cache;
import org.example.LRU.LRUEviction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try{

            DBStorage<String, String> dbStorageImp = new DBStorageImp<>();
            CacheStorage<String, String> cacheStorage = new InMemoryCache<>(4);
            EvictionAlgorithm<String> lru = new LRUEviction<>();
            WritePolicy<String, String> writeThrough = new WriteThroughPolicy<>();
            // KeyBasedExecutor keyBasedExecutor = new KeyBasedExecutor(2);
            Cache<String,String> cache = new Cache<>(dbStorageImp, cacheStorage, writeThrough, lru, 2);


            cache.put("A", "A").join();
            cache.put("B", "B").join();
            cache.put("C", "C").join();
            cache.put("D", "D").join();
            cache.put("E", "E").join();
            cache.put("F", "F").join();


            System.out.println("Start");

            try{
                String value = cache.accessKey("F").join();
                System.out.println("F is printed");

                 value = cache.accessKey("A").join();
                System.out.println("A is printed");
            }
            catch(Exception ex){
                System.out.println("A is not printed");
            }





        }
        catch(Exception e){

        }

    }
}