// Problem: Leetcode 563. Binary Tree Tilt (binary-tree-tilt)
// https://leetcode.com/problems/binary-tree-tilt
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
    
    int findTilt(TreeNode* root) {
        if (root == NULL) return 0;
        
        int res = 0;
        findTilt(root, &res);
        return res;
    }
    
    int findTilt(TreeNode* root, int *acc) {
        if (root == NULL) return 0;
        
        int sumLeft = findTilt(root->left, acc);
        int sumRight = findTilt(root->right, acc);
        
        int tilt = abs(sumLeft - sumRight);
        
        *acc += tilt;
        
        return sumLeft + sumRight + root->val;
    }
};