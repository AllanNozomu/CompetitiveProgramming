// Problem: URI / beecrowd 1195
// https://judge.beecrowd.com/pt/problems/view/1195
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb;

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }

        Node(int value) {
            this(value, null, null);
        }
    }

    public static void main(String[] args) throws IOException {
        int cases = Integer.parseInt(bf.readLine());

        for(int i = 0; i < cases; ++i) {
            int n = Integer.parseInt(bf.readLine());
            var numbers = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

            Node root = null;
            for(int j = 0; j < n; ++j) {
                if (root == null) {
                    root = new Node(numbers[j]);
                } else {
                    insert(root, numbers[j]);
                }
            }
            sb = new StringBuilder();
            sb.setLength(0);

            sb.append("Case ").append(i + 1).append(":\n");
            sb.append("Pre.:");
            preOrder(root);
            sb.append("\nIn..:");
            inOrder(root);
            sb.append("\nPost:");
            postOrder(root);
            sb.append("\n");
            System.out.println(sb);
        }
    }

    public static void insert(Node node, int value) {
        if (value < node.value) {
            if (node.left == null) {
                node.left = new Node(value);
                return;
            }
            insert(node.left, value);
            return;
        }
        if (node.right == null) {
            node.right = new Node(value);
            return;
        }
        insert(node.right, value);
    }

    public static void preOrder(Node node) {
        if (node == null) {
            return;
        }
        sb.append(" ").append(node.value);
        preOrder(node.left);
        preOrder(node.right);
    }

    public static void inOrder(Node node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        sb.append(" ").append(node.value);
        inOrder(node.right);
    }

        public static void postOrder(Node node) {
        if (node == null) {
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        sb.append(" ").append(node.value);
    }
}