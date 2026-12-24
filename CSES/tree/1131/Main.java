// Problem: CSES 1131
// https://cses.fi/problemset/task/1131
import java.io.DataInputStream;
import java.io.IOException;
import java.util.*;

public class Main {
    static final int __BUF_SIZE = 1 << 16;
    static final DataInputStream __in = new DataInputStream(System.in);
    static final byte[] __buf = new byte[__BUF_SIZE];
    static int __bufLen = 0, __bufPtr = 0;

    // Next byte without consuming it, or -1 at end of input
    private static int __peekByte() throws IOException {
        if (__bufPtr == __bufLen) {
            __bufLen = __in.read(__buf, 0, __BUF_SIZE);
            __bufPtr = 0;
            if (__bufLen <= 0) { __bufLen = 0; return -1; }
        }
        return __buf[__bufPtr];
    }

    private static int __readByte() throws IOException {
        int c = __peekByte();
        if (c != -1) __bufPtr++;
        return c;
    }

    private static long readLong() throws IOException {
        int c = __readByte();
        while (c != '-' && (c < '0' || c > '9')) c = __readByte();
        boolean neg = false;
        if (c == '-') { neg = true; c = __readByte(); }
        long res = 0;
        while (c >= '0' && c <= '9') {
            res = res * 10 + (c - '0');
            c = __readByte();
        }
        return neg ? -res : res;
    }

    private static int readInt() throws IOException {
        return (int) readLong();
    }

    private static double readDouble() throws IOException {
        int c = __readByte();
        while (c != '-' && c != '.' && (c < '0' || c > '9')) c = __readByte();
        boolean neg = false;
        if (c == '-') { neg = true; c = __readByte(); }
        double res = 0;
        while (c >= '0' && c <= '9') {
            res = res * 10 + (c - '0');
            c = __readByte();
        }
        if (c == '.') {
            c = __readByte();
            long frac = 0, scale = 1;
            while (c >= '0' && c <= '9') {
                if (scale < 1_000_000_000_000_000_000L) { // keep up to 18 fractional digits
                    frac = frac * 10 + (c - '0');
                    scale *= 10;
                }
                c = __readByte();
            }
            res += (double) frac / scale;
        }
        return neg ? -res : res;
    }

    // Skips whitespace and returns the next byte, or -1 at end of input
    private static int __skipSpaces() throws IOException {
        int c = __readByte();
        while (c != -1 && c <= ' ') c = __readByte();
        return c;
    }

    // Next non-whitespace character, or '\0' at end of input
    private static char readChar() throws IOException {
        int c = __skipSpaces();
        return c == -1 ? '\0' : (char) c;
    }

    // Next whitespace-separated token (e.g. a word or a grid row), or null at end of input
    private static String readString() throws IOException {
        int c = __skipSpaces();
        if (c == -1) return null;
        StringBuilder sb = new StringBuilder();
        while (c > ' ') {
            sb.append((char) c);
            c = __readByte();
        }
        return sb.toString();
    }

    // Rest of the current line (spaces kept, '\r' dropped), or null at end of input
    private static String readLine() throws IOException {
        int c = __readByte();
        if (c == -1) return null;
        StringBuilder sb = new StringBuilder();
        while (c != -1 && c != '\n') {
            if (c != '\r') sb.append((char) c);
            c = __readByte();
        }
        return sb.toString();
    }

    // True if there is another token left; skips whitespace but consumes nothing else
    private static boolean hasNext() throws IOException {
        int c = __peekByte();
        while (c != -1 && c <= ' ') {
            __bufPtr++;
            c = __peekByte();
        }
        return c != -1;
    }

    static class Node {
        int value;
        ArrayList<Node> children;

        Node(int value) {
            this.value = value;
            children = new ArrayList<>();
        }
    }

    static class Pair {
        Node node;
        int height;

        Pair(Node node, int height) {
            this.node = node;
            this.height = height;
        }
    }

    private static void addEdge(Node node1, Node node2) {
        node1.children.add(node2);
        node2.children.add(node1);
    }

    private static Pair height(Node node, boolean[] visited) {
        if (node == null) return new Pair(null, 0);

        int maxHeight = 0;
        Node maxNode = node;

        Stack<Pair> stack = new Stack<>();
        stack.add(new Pair(node, 1));
        visited[node.value] = true;

        while(!stack.isEmpty()) {
            var currentPair = stack.pop();

            if (currentPair.height > maxHeight) {
                maxHeight = currentPair.height;
                maxNode = currentPair.node;
            }
            for (var child : currentPair.node.children) {
                if (!visited[child.value]) {
                    visited[child.value] = true;
                    stack.add(new Pair(child, currentPair.height + 1));
                }
            }
        }
        return new Pair(maxNode, maxHeight);
    }


    public static void main(String[] args) throws IOException {
        int n = readInt();

        Node[] nodes = new Node[n + 1];
        for (int i = 0; i < n; ++i) {
            nodes[i + 1] = new Node(i + 1);
        }
        for (int i = 0 ; i < n - 1; ++i) {
            int edge1 = readInt();
            int edge2 = readInt();

            Node n1 = nodes[edge1];
            Node n2 = nodes[edge2];

            addEdge(n1, n2);
        }
        boolean[] visited = new boolean[n + 1];
        var distantNode = height(nodes[1], visited);

        visited = new boolean[n + 1];
        var res = height(distantNode.node, visited);

        System.out.println(res.height - 1);
    }
}
