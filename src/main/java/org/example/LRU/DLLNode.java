package org.example.LRU;

public class DLLNode<K> {
    K key;
    DLLNode<K> prev;
    DLLNode<K> next;

    DLLNode(K key){
        this.key = key;
    }

    DLLNode(){
        key = null;
    }





}
