package org.example.LRU;

public class DLL<K> {

    DLLNode<K> head;
    DLLNode<K> tail;

    DLL(){
        head = new DLLNode<K>();
        tail = new DLLNode<K>();

        head.next = tail;
        tail.prev = head;
    }


    public void removeNode(DLLNode node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = null;
        node.prev = null;
    }


    public void addTail(DLLNode<K> node){
            node.next = tail;
            node.prev = tail.prev;

            tail.prev.next = node;
            tail.prev = node;
    }


    public DLLNode<K> removeHead(){
        DLLNode<K> node = head.next;
        head.next.next.prev = head;
        head.next = head.next.next;
        node.next  = null;
        node.prev = null;
        return node;
    }

    public void shift(){
        DLLNode<K> node = removeHead();
        addTail(node);
    }

}
