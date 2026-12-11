// Problem: Leetcode 1026. Maximum Difference Between Node and Ancestor (maximum-difference-between-node-and-ancestor)
// https://leetcode.com/problems/maximum-difference-between-node-and-ancestor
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
    int maxAncestorDiff(TreeNode* root) {
        if (root == NULL) return 0;
        
        int res = 0;
        
        minMax(root, &res);
        return res;
    }
    
    pair<int, int> minMax(TreeNode* root, int* res) {
        if (root->left != NULL) {
            pair<int, int> resLeft = minMax(root->left, res);
            if (root->right != NULL) {
                pair<int, int> resRight = minMax(root->right, res);
                
                *res = max({*res, abs(root->val - resLeft.first), abs(root->val - resLeft.second),
                           abs(root->val - resRight.first), abs(root->val - resRight.second)});
                
                return make_pair(min({resLeft.first, resRight.first, root->val}), 
                                max({resLeft.second, resRight.second, root->val}));
            } else {
                *res = max({*res, abs(root->val - resLeft.first), abs(root->val - resLeft.second)});
                
                return make_pair(min({resLeft.first, root->val}), 
                                max({resLeft.second, root->val}));
            }
        } else {
            if (root->right != NULL) {
                pair<int, int> resRight = minMax(root->right, res);
                
                *res = max({*res, abs(root->val - resRight.first), abs(root->val - resRight.second)});
                
                return make_pair(min({resRight.first, root->val}), 
                                max({resRight.second, root->val}));
            } else {
                return make_pair(root->val, root->val);
            }
        }
    }
};