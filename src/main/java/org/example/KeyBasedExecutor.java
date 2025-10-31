package org.example;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public class KeyBasedExecutor {

    ExecutorService[] executors;
    int executorsCount;

    public KeyBasedExecutor(int executorsCount){
        this.executorsCount = executorsCount;
        executors = new ExecutorService[executorsCount];
        for(int i=0;i<executorsCount;i++)executors[i] = Executors.newSingleThreadExecutor();
    }


    int getExecutorIndex(Object key){
        return Math.abs( key.hashCode()%executorsCount );
    }


    public<T> CompletableFuture<T> execute(Object key, Supplier<T> supplier){
        int index = getExecutorIndex(key);
        ExecutorService executorService = executors[index];
        return CompletableFuture.supplyAsync(supplier, executorService);
    }


    public void shutDown(){
        for(int i=0;i<executorsCount;i++)executors[i].shutdown();
    }







}
