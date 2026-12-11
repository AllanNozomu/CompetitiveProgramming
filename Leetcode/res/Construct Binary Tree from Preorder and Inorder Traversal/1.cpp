// Problem: Leetcode 105. Construct Binary Tree from Preorder and Inorder Traversal (construct-binary-tree-from-preorder-and-inorder-traversal)
// https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal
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
    TreeNode* buildTree(vector<int>& preorder, vector<int>& inorder) {
        return buildTree(preorder, inorder, 0, preorder.size() - 1, 0, preorder.size() - 1);
    }
    
    TreeNode* buildTree(vector<int>& preorder, vector<int>& inorder, int pleft, int pright, int ileft, int iright) {
        if (pleft > pright || ileft > iright) return NULL;
        
        TreeNode* root = new TreeNode();
        root->val = preorder[pleft];
        for (int i = ileft; i <= iright; ++i){
            if (inorder[i] == preorder[pleft]) {
                root->left = buildTree(preorder, inorder, pleft + 1, pleft + i, ileft, i - 1);
                root-> right = buildTree(preorder, inorder, pleft + (i - ileft) + 1, pright, i + 1, iright);
            }
        }
        return root;
    }
};