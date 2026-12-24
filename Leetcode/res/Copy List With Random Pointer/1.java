// Problem: Leetcode 138. Copy List With Random Pointer (copy-list-with-random-pointer)
// https://leetcode.com/problems/copy-list-with-random-pointer
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

import java.util.HashMap;

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        var newNodes = createNewNodes(head);
        linkNodes(head, newNodes);

        return newNodes.get(head);
    }

    public HashMap<Node, Node> createNewNodes(Node head) {
        HashMap<Node, Node> newNodes = new HashMap<>();

        while(head != null) {
            newNodes.put(head, new Node(head.val));
            head = head.next;
        }

        return newNodes;
    }

    public void linkNodes(Node head, HashMap<Node, Node> newNodes) {
        while(head != null) {
            var newNode = newNodes.get(head);
            if (head.random != null) {
                var newRand = newNodes.get(head.random);
                newNode.random = newRand;
            }
            if (head.next != null) {
                var newNext = newNodes.get(head.next);
                newNode.next = newNext;
            }

            head = head.next;
        }
    }
}