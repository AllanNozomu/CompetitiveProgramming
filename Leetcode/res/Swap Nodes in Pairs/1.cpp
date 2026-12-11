// Problem: Leetcode 24. Swap Nodes in Pairs (swap-nodes-in-pairs)
// https://leetcode.com/problems/swap-nodes-in-pairs
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* swapPairs(ListNode* head) {
        if (head == NULL || head->next == NULL)
            return head;
        
        ListNode *newHead = head->next;
        ListNode *nextHead = head->next->next;
        head->next->next = head;
        head->next = swapPairs(nextHead);
            return newHead;
    }
};