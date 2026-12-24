// Problem: GeeksForGeeks: Merge Two Sorted Linked Lists (merge-two-sorted-linked-lists)
// https://www.geeksforgeeks.org/problems/merge-two-sorted-linked-lists/1
import java.util.*;

/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        if (head2 == null) {
            return head1;
        }
        if (head1.data < head2.data) {
            head1.next = sortedMerge(head2, head1.next);
            return head1;
        } else {
            head2.next = sortedMerge(head1, head2.next);
            return head2;
        }
    }
}