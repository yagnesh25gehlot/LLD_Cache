package org.example.LRU;

import org.example.EvictionAlgorithm;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LRUEviction<K> implements EvictionAlgorithm<K> {

    public DLL<K> dll;
    public Map<K, DLLNode<K>> map;

    public LRUEviction(){
        dll = new DLL<K>();
        map = new ConcurrentHashMap<>();
    }


    @Override
    public void keyAccessed(K key) {
        if(map.containsKey(key)){
            DLLNode<K> node = map.get(key);
            dll.removeNode(node);
            dll.addTail(node);
        }
        else{
            DLLNode<K> node = new DLLNode<>(key);
            dll.addTail(node);
            map.put(key, node);
        }

    }


    @Override
    public K evictKey() {
            DLLNode<K> node = dll.head.next;
            dll.removeNode(node);
            map.remove(node.key);
            return node.key;
    }



}
