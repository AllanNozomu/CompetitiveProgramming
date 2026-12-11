// Problem: Leetcode 445. Add Two Numbers II (add-two-numbers-ii)
// https://leetcode.com/problems/add-two-numbers-ii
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
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        if (l1 == NULL) {
            if (l2 == NULL) return new ListNode();
            else return l1;
        } else {
            if (l2 == NULL) return l2;
        }
        
        stack<int> s1, s2;
        
        while(l1 != NULL) {
            s1.push(l1->val);
            l1 = l1->next;
        }
        while(l2 != NULL) {
            s2.push(l2->val);
            l2 = l2->next;
        }
        int carry = 0;
        ListNode* prev = NULL;
        ListNode* curr;
        while(!s1.empty() && !s2.empty()) {
            int c1 = s1.top(), c2 = s2.top();
            s1.pop();
            s2.pop();
            
            curr = new ListNode((c1 + c2 + carry) % 10, prev);
            carry = (c1 + c2 + carry) / 10;
            prev = curr;
            
        }
        while(!s1.empty()) {
            int c1 = s1.top();
            s1.pop();
            
            curr = new ListNode((c1 + carry) % 10, prev);
            carry = (c1 + carry) / 10;
            prev = curr;
        }
        while(!s2.empty()) {
            int c2 = s2.top();
            s2.pop();
            
            curr = new ListNode((c2 + carry) % 10, prev);
            carry = (c2 + carry) / 10;
            prev = curr;
        }
        if (carry) {
            curr = new ListNode(carry, prev);
        }
        return curr;
    }
};