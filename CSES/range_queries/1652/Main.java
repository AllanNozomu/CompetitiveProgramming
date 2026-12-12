// Problem: CSES 1652
// https://cses.fi/problemset/task/1652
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

    public static void main(String[] args) throws IOException {
        int n = readInt();
        int q = readInt();

        int[][] prefix = new int[n][n + 1];
        for (int i = 0 ; i < n; ++i) {
            for (int j = 1; j <= n; ++j) {
                char cell = readChar();
                prefix[i][j] = prefix[i][j-1];
                if (cell == '*') {
                    prefix[i][j]++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
    
        while(q-- > 0) {
            int x1 = readInt() - 1;
            int y1 = readInt() - 1;
            int x2 = readInt() - 1;
            int y2 = readInt();

            int trees = 0;
            for (int x = x1; x <= x2; x++) {
                trees += prefix[x][y2] - prefix[x][y1];
            }
            sb.append(trees).append("\n");
        }
        System.out.println(sb.toString());
    }
}
