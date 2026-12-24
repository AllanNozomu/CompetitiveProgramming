// Problem: Leetcode 1448. Count Good Nodes In Binary Tree (count-good-nodes-in-binary-tree)
// https://leetcode.com/problems/count-good-nodes-in-binary-tree
// Definition for a binary tree node.
// public class TreeNode {
//     int val;
//     TreeNode left;
//     TreeNode right;

//     TreeNode() {
//     }

//     TreeNode(int val) {
//         this.val = val;
//     }

//     TreeNode(int val, TreeNode left, TreeNode right) {
//         this.val = val;
//         this.left = left;
//         this.right = right;
//     }
// }

class Solution {
    public int goodNodes(TreeNode root) {
        return goodNodes(root, root.val);
    }

    public int goodNodes(TreeNode root, int maxUpperValue) {
        if (root == null) {
            return 0;
        }
        int counter = 0;
        if (root.val >= maxUpperValue) {
            counter++;
            maxUpperValue = root.val;
        }
        counter += goodNodes(root.left, maxUpperValue);
        counter += goodNodes(root.right, maxUpperValue);
        return counter;
    }
}