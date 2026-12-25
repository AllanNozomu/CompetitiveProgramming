// Problem: GeeksForGeeks: Maximum Path Sum (maximum-path-sum-from-any-node)
// https://www.geeksforgeeks.org/problems/maximum-path-sum-from-any-node/1
// Structure of binary tree node
class Node{
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}

class Solution {
    int maxSum;

    int findMaxSum(Node root) {
        if (root == null) return 0;

        maxSum = root.data;
        findMaxSumAux(root);

        return maxSum;
    }

    int findMaxSumAux(Node node) {
        if (node == null) return 0;

        int maxLeft = findMaxSumAux(node.left);
        int maxRight = findMaxSumAux(node.right);
        int maxLeftRight = Math.max(maxLeft, maxRight);
        int maxCurrent = Math.max(node.data, maxLeftRight + node.data);
        maxCurrent = Math.max(maxCurrent, maxLeft + maxRight + node.data);

        maxSum = Math.max(maxSum, maxCurrent);

        int maxReturn = Math.max(maxLeftRight + node.data, node.data);

        return maxReturn;
    }
}