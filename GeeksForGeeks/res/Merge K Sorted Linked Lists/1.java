// Problem: GeeksForGeeks: Merge K Sorted Linked Lists (merge-k-sorted-linked-lists)
// https://www.geeksforgeeks.org/problems/merge-k-sorted-linked-lists/1
import java.util.*;

class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}

class Solution {
    public Node mergeKLists(Node[] arr) {
        Node mergedList = null;

        PriorityQueue<Node> arrHeads = new PriorityQueue<>((arr1, arr2) -> {
            return Integer.compare(arr1.data, arr2.data);
        });

        for (Node head : arr) {
            arrHeads.add(head);
        }

        Node previous = null;
        while(!arrHeads.isEmpty()) {
            var current = arrHeads.poll();

            if (previous == null) {
                mergedList = current;
            } else {
                previous.next = current;
            }
            if (current.next != null) {
                arrHeads.offer(current.next);
            }
            previous = current;
        }

        return mergedList;
    }
}