// Problem: Leetcode 143. Reorder List (reorder-list)
// https://leetcode.com/problems/reorder-list
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
// public class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
// }

class Solution {
    public void reorderList(ListNode head) {
        printList(head);
        ListNode halfHead = halfList(head);
        printList(head);
        printList(halfHead);
        halfHead = reverse(halfHead);
        printList(halfHead);
        join(head, halfHead);
        printList(head);
    }

    public int length(ListNode head) {
        if (head == null) {
            return 0;
        }
        return 1 + length(head.next);
    }

    public ListNode halfList(ListNode head) {
        int halfLength = (length(head) + 1) / 2;
        return halfList(head, halfLength - 1);
    }

    public ListNode halfList(ListNode node, int counter) {
        if (counter == 0) {
            ListNode result = node.next;
            node.next = null;
            return result;
        }
        return halfList(node.next, counter - 1);
    }

    public ListNode reverse(ListNode head) {
        if (head == null){
            return null;
        }
        if (head.next == null) {
            return head;
        }
        ListNode newHead = reverse(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;
    }

    public ListNode join(ListNode head1, ListNode head2) {
        if (head2 == null) {
            return head1;
        }
        head2.next = join(head1.next, head2.next);
        head1.next = head2;
        return head1;
    }

    public void printList(ListNode head) {
        // StringBuilder sb = new StringBuilder();
        // printList(head, sb);
        // System.out.println(sb);
    }

    public void printList(ListNode head, StringBuilder sb) {
        if (head == null) {
            sb.append(" NULL");
        } else {
            sb.append(String.format(" %d -> ", head.val, sb));
            printList(head.next, sb);
        }
    }
}