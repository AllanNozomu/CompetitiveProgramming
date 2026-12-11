// Problem: Leetcode 142. Linked List Cycle II (linked-list-cycle-ii)
// https://leetcode.com/problems/linked-list-cycle-ii
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode(int x) : val(x), next(NULL) {}
 * };
 */
class Solution {
public:
    ListNode *detectCycle(ListNode *head) {
        unordered_map<ListNode*, int> visited;
        
        while(head != NULL){
            if (visited[head]) 
                return head;
            visited[head] = 1;
            head = head->next;
        }
        return NULL;
    }
};