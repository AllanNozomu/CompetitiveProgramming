// Problem: GeeksForGeeks: Serialize And Deserialize A Binary Tree (serialize-and-deserialize-a-binary-tree)
// https://www.geeksforgeeks.org/problems/serialize-and-deserialize-a-binary-tree/1
import java.util.*;

// Structure of binary tree node 
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class Solution {

    public ArrayList<Integer> serialize(Node root) {
        ArrayList<Integer> serializedTree = new ArrayList<>();

        ArrayDeque<Optional<Node>> stack = new ArrayDeque<>();
        stack.add(Optional.of(root));

        while(!stack.isEmpty()) {
            var currentNode = stack.poll();

            if (currentNode.isEmpty()) {
                serializedTree.add(null);
            } else {
                var node = currentNode.get();
                serializedTree.add(node.data);
                stack.offer(Optional.ofNullable(node.left));
                stack.offer(Optional.ofNullable(node.right));
            }
        }
        return serializedTree;
    }

    public Node deSerialize(ArrayList<Integer> arr) {
        Node root = new Node(arr.get(0));
    
        ArrayDeque<Node> nodes = new ArrayDeque<>();
        nodes.offer(root);

        boolean left = true;
        Node node = nodes.poll();
        for (int i = 1; i < arr.size(); ++i, left = !left) {
            var data = arr.get(i);
            if (data != null) {
                if (left) {
                    node.left = new Node(data);
                    nodes.offer(node.left);
                } else {
                    node.right = new Node(data);
                    nodes.offer(node.right);
                }
            }
            if (!left) {
                node = nodes.poll();
            }
        }

        return root;
    }
};
/*
[8, 9, N, 7, 3, 10, N, N, N, 1, N,  N,  N]
[0, 1, 2, 3, 4, 5,  6, 7, 8, 9, 10, 11, 12]
*/