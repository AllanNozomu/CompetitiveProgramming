// Problem: CSES 1757
// https://cses.fi/problemset/task/1757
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
        int courses = readInt();
        int dependencies = readInt();

        HashSet<Integer>[] blockedBy = new HashSet[courses + 1];
        HashSet<Integer>[] unblocks = new HashSet[courses + 1];
        for (int i = 1 ; i <= courses; ++i) {
            blockedBy[i] = new HashSet<>();
            unblocks[i] = new HashSet<>();
        }

        for (int i = 0; i < dependencies; ++i) {
            int requisite = readInt();
            int course = readInt();
            blockedBy[course].add(requisite);
            unblocks[requisite].add(course);
        }

        ArrayDeque<Integer> order = gerOrder(blockedBy, unblocks);

        StringBuilder sb = new StringBuilder();
        for (int course : order){
            sb.append(course).append(' ');
        }
        System.out.println(sb);
    }

    static ArrayDeque<Integer> gerOrder(HashSet<Integer>[] blockedBy, HashSet<Integer>[] unblocks) {
        ArrayDeque<Integer> order = new ArrayDeque<>();

        PriorityQueue<Integer> finalCourses = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 1 ; i < unblocks.length; ++i) {
            if (unblocks[i].isEmpty()) {
                finalCourses.add(i);
            }
        }
        while(!finalCourses.isEmpty()) {
            int currentCourse = finalCourses.poll();

            order.push(currentCourse);
            
            for (var requisite : blockedBy[currentCourse]) {
                unblocks[requisite].remove(currentCourse);
                if (unblocks[requisite].isEmpty()) {
                    finalCourses.add(requisite);
                }
            }
        }

        return order;
    }
}
