// Problem: CSES 1676
// https://cses.fi/problemset/task/1676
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

    static class DisjointSet {
        int[] sizes;
        int[] parents;
        int qty;
        int maxSize;

        DisjointSet(int n) {
            sizes = new int[n + 1];
            parents = new int[n + 1];
            qty = n;
            maxSize = 1;
            for (int i = 1 ; i <= n; ++i) {
                sizes[i] = 1;
                parents[i] = i;
            }
        }

        public int find(int x) {
            int parent = x;
            while(parents[parent] != parent) {
                parent = parents[parent];
            }
            pathCompression(parent, x);
            return parent;
        }

        private void pathCompression(int newParent, int x) {
            int parent = x;
            while(parents[parent] != parent) {
                int temp = parents[parent];
                parents[parent] = newParent;
                parent = temp;
            }
        }

        public boolean union(int x, int y) {
            int parentX = find(x);
            int parentY = find(y);
            if (parentX == parentY) {
                return false;
            }
            parents[parentX] = parentY;
            sizes[parentX] += sizes[parentY];
            sizes[parentY] = sizes[parentX];

            maxSize = Math.max(maxSize, sizes[parentX]);
            qty--;
            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        int cities = readInt();
        int roads = readInt();

        StringBuilder sb = new StringBuilder();
        DisjointSet ds = new DisjointSet(cities);
        for (int i = 0; i < roads; ++i) {
            int from = readInt();
            int to = readInt();
            
            ds.union(from, to);
            sb.append(ds.qty).append(' ').append(ds.maxSize).append('\n');
        }
        System.out.print(sb);
    }
}
