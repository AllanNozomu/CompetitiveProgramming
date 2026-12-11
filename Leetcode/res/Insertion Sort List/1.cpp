// Problem: Leetcode 147. Insertion Sort List (insertion-sort-list)
// https://leetcode.com/problems/insertion-sort-list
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
    ListNode* insertionSortList(ListNode* head) {
        ListNode* resHead = NULL;
        
        while(head != NULL) {
            ListNode* next = head->next;
            
            ListNode* curr = resHead;
            ListNode* prev = NULL;
            while (curr != NULL && curr->val < head->val) {
                prev = curr;
                curr = curr->next;
            }
            if (prev == NULL) {
                resHead = head;
                head->next = curr;
            } else {
                prev->next = head;
                head->next = curr;
            }
            head = next;
        }
        return resHead;
    }
};