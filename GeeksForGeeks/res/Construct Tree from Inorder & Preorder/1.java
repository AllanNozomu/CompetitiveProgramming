// Problem: GeeksForGeeks: Construct Tree from Inorder & Preorder (construct-tree-1)
// https://www.geeksforgeeks.org/problems/construct-tree-1/1
import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class Solution {
    public static Node buildTree(int inorder[], int preorder[]) {
        HashMap<Integer, Integer> inorderMap = new HashMap<>();

        for (int i = 0; i < inorder.length; ++i){
            inorderMap.put(inorder[i], i);
        }

        Node root = buildTree(inorder, preorder, 0, inorder.length - 1, new int[1], inorderMap);

        return root;
    }

    public static Node buildTree(int inorder[], int preorder[], int start, int end, int[] index, HashMap<Integer, Integer> inorderMap) {
        if (index[0] >= preorder.length) return null;
        
        int position = inorderMap.get(preorder[index[0]]);

        if (position < start || position > end || start > end) {
            return null;
        }
        Node node = new Node(preorder[index[0]]);
        index[0]++;
        node.left = buildTree(inorder, preorder, start, position - 1, index, inorderMap);
        node.right = buildTree(inorder, preorder, position + 1, end, index, inorderMap);

        return node;
    }
}