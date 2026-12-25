// Problem: Leetcode 146. LRU Cache (lru-cache)
// https://leetcode.com/problems/lru-cache

import java.util.HashMap;

class LRUCache {

    class Node {
        int key;
        int value;
        Node previous;
        Node next;

        Node(int key, int value) {
            this.value = value;
            this.key = key;
            previous = null;
            next = null;
        }
    }

    Node begin;
    Node end;
    int capacity;
    HashMap<Integer, Node> nodeAccess;

    public LRUCache(int capacity) {
        begin = null;
        end = null;
        this.capacity = capacity;
        nodeAccess = new HashMap<>();
    }
    
    public int get(int key) {
        if (contains(key)) {
            var node = nodeAccess.get(key);
            remove(node);
            push(node);
            return node.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if (nodeAccess.containsKey(key)) {
            var node = nodeAccess.get(key);
            node.value = value;
            remove(node);
            push(node);
        } else {
            var newNode = new Node(key, value);
            nodeAccess.put(key, newNode);

            if (nodeAccess.size() > capacity) {
                nodeAccess.remove(begin.key);
                remove(begin);
                push(newNode);
            } else {
                push(newNode);
            }
        }
    }

    private void remove(Node node) {
        if (node.previous == null) {
            begin = node.next;
        } else {
            node.previous.next = node.next;
        }
        if (node.next == null) {
            end = node.previous;
        } else {
            node.next.previous = node.previous;
        }
    }

    private void push(Node node) {
        if (begin == null) {
            begin = node;
            end = node;
        } else {
            node.previous = end;
            node.next = null;
            end.next = node;
            end = node;
        }
    }

    private boolean contains(int key) {
        return nodeAccess.containsKey(key);
    }

    private void print() {
        StringBuilder sb = new StringBuilder();
        Node curr = begin;
        while(curr != null) {
            sb.append(curr.value).append(" -> ");
            curr = curr.next;
        }
        System.out.println(sb.toString());
        sb = new StringBuilder();
        curr = end;
        while(curr != null) {
            sb.append(curr.value).append(" -> ");
            curr = curr.previous;
        }
        System.out.println(sb.toString());
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */