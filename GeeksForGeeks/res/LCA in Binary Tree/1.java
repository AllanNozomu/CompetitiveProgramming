// Problem: GeeksForGeeks: LCA in Binary Tree (lowest-common-ancestor-in-a-binary-tree)
// https://www.geeksforgeeks.org/problems/lowest-common-ancestor-in-a-binary-tree/1
import java.util.*;

/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
}
}*/
// class Node {
//     int data;
//     Node left;
//     Node right;

//     Node(int val) {
//         this.data = val;
//         left = right = null;
//     }
// }

class Solution {
    Node lca(Node root, int n1, int n2) {
        var parents = getParentGraph(root);
        var nodes = getNodeMap(root);

        var node1 = nodes.get(n1);
        var node2 = nodes.get(n2);
        var s1 = getPathStack(node1, parents);
        var s2 = getPathStack(node2, parents);

        Node lca = root;
        while(!s1.isEmpty() && !s2.isEmpty()) {
            if (s1.peek() != s2.peek()) break;
            lca = s1.pop();
            s2.pop();
        }
        return lca;
    }

    record Parent(Node node, Node parent) {
    }

    private ArrayDeque<Node> getPathStack(Node node, HashMap<Node, Node> parents) {
        ArrayDeque<Node> nodeStack = new ArrayDeque<>();

        while(node != null) {
            nodeStack.push(node);
            node = parents.get(node);
        }
        return nodeStack;
    }

    private HashMap<Node, Node> getParentGraph(Node root) {
        HashMap<Node, Node> parents = new HashMap<>();

        ArrayDeque<Parent> queue = new ArrayDeque<>();
        queue.push(new Parent(root, null));

        while(!queue.isEmpty()) {
            var current = queue.poll();

            parents.put(current.node(), current.parent());

            if (current.node.left != null) {
                queue.offer(new Parent(current.node.left, current.node));
            }
            if (current.node.right != null) {
                queue.offer(new Parent(current.node.right, current.node));
            }
        }
        return parents;
    }

    private HashMap<Integer, Node> getNodeMap(Node root) {
        HashMap<Integer, Node> nodes = new HashMap<>();

        ArrayDeque<Node> queue = new ArrayDeque<>();
        queue.add(root);

        while(!queue.isEmpty()) {
            var current = queue.poll();

            nodes.put(current.data, current);

            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }
        return nodes;
    }
}