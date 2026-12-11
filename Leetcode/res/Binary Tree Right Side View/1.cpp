// Problem: Leetcode 199. Binary Tree Right Side View (binary-tree-right-side-view)
// https://leetcode.com/problems/binary-tree-right-side-view
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    void righSideViewAux(TreeNode* root, int level, vector<int>& values) {
        if (root == NULL) return;
        if (values.size() < level ) return;
        
        if (values.size() == level)
            values.push_back(root->val);
        
        righSideViewAux(root->right, level + 1, values);
        righSideViewAux(root->left, level + 1, values);
    }
    
    vector<int> rightSideView(TreeNode* root) {
        vector<int> values;
        righSideViewAux(root, 0, values);
        
        return values;
    }
};