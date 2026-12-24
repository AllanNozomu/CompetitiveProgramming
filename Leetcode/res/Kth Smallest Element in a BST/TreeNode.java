// Problem: Leetcode 230. Kth Smallest Element in a BST (kth-smallest-element-in-a-bst)
// https://leetcode.com/problems/kth-smallest-element-in-a-bst
//   Definition for a binary tree node.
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
    record Pair(int position, int val) {}

    public int kthSmallest(TreeNode root, int k) {
        return kthSmallest(root, k, 0).val;
    }

    public Pair kthSmallest(TreeNode root, int k, int offset){
        if (root == null) {
            return new Pair(0, 0);
        }
        var leftPair = kthSmallest(root.left, k, offset);
        if (leftPair.position == k) return leftPair;

        var current = leftPair.position + offset + 1;
        if (current == k) {
            return new Pair(current, root.val);
        }

        var rightPair = kthSmallest(root.right, k, current);
        if (rightPair.position == k) return rightPair;
        
        return new Pair(leftPair.position + rightPair.position + 1, 0);
    }
}