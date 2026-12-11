// Problem: Leetcode 108. Convert Sorted Array to Binary Search Tree (convert-sorted-array-to-binary-search-tree)
// https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    TreeNode* sortedArrayToBST(vector<int>& nums) {
        return aux(nums, 0, nums.size() - 1);
    }
    
    TreeNode* aux(vector<int>& nums, int left, int right) {
        if (left > right) return NULL;
        
        int mid = (left + right) / 2;
        TreeNode* node = new TreeNode(
            nums[mid],
            aux(nums, left, mid - 1),
            aux(nums, mid + 1, right)
        );
        return node;
    }
};