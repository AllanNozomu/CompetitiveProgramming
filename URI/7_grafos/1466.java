// Problem: URI / beecrowd 1466
// https://judge.beecrowd.com/pt/problems/view/1466
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
    static HashMap<Integer, HashMap<Integer, Integer>> graph;
    static boolean[] visited;


    static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
            this.left = this.right = null;
        }

    }
    
    public static void main(String[] args) throws IOException {

        var cases = Integer.parseInt(bf.readLine());

        for (int i = 0; i < cases; ++i) {
            int nodes = Integer.parseInt(bf.readLine());

            Node root = null;
            for (var valueStr : bf.readLine().strip().split(" ")) {
                int value = Integer.parseInt(valueStr);
                if (root == null) {
                    root = new Node(value);
                } else {
                    insertNode(root, value);
                }
            }

            var result = new ArrayList<String>();
            bfs(root, result);

            System.out.println(String.format("Case %d:", i + 1));
            System.out.println(String.join(" ", result));
            System.out.println();
        }
    }

    static void bfs(Node root, List<String> res) {
        Queue<Node> q = new LinkedList<Node>();
        q.add(root);
        
        while(!q.isEmpty()) {
            var curr = q.poll();
            res.add(curr.value + "");
            if (curr.left != null) {
                q.add(curr.left);
            }
            if (curr.right != null) {
                q.add(curr.right);
            }
        }
    }

    static void insertNode(Node node, int value) {
        if (value < node.value) {
            if (node.left == null) {
                node.left = new Node(value);
            } else {
                insertNode(node.left, value);
            }

        } else {
            if (node.right == null) {
                node.right = new Node(value);
            } else {
                insertNode(node.right, value);
            }
        }
    }
}