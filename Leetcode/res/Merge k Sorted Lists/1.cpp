// Problem: Leetcode 23. Merge k Sorted Lists (merge-k-sorted-lists)
// https://leetcode.com/problems/merge-k-sorted-lists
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
    ListNode* mergeKLists(vector<ListNode*>& lists) {
        priority_queue<pair<int, ListNode*>> nodes_queue;
        ListNode* new_head = NULL, *previous_node;
        
        for (ListNode* head : lists){
            if (head != NULL)
                nodes_queue.push({-head->val, head});
        }
        
        while(!nodes_queue.empty()){
            ListNode* currNode = nodes_queue.top().second;
            nodes_queue.pop();
            
            if (new_head == NULL){
                new_head = currNode;
            } else{
                previous_node->next = currNode;
            }
            if (currNode->next != NULL){
                nodes_queue.push({-currNode->next->val, currNode->next});
            }
            previous_node = currNode;
        }
        
        return new_head;
    }
};