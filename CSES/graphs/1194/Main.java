// Problem: CSES 1194
// https://cses.fi/problemset/task/1194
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
        int m = readInt();
        ArrayList<int[]> monsters = new ArrayList<>();
        int[] myPosition = null;

        char[][] maze = new char[n][m];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                char cell = readChar();
                maze[i][j] = cell;
                if (cell == 'A') {
                    myPosition = makePair(i, j);
                } else if (cell == 'M') {
                    monsters.add(makePair(i, j));
                }
            }
        }
        var exitCordinates = bfs(maze, myPosition, monsters);
        // printMaze(maze);
        if (exitCordinates != null) {
            String path = backtrack(exitCordinates, maze);
            System.out.println("YES");
            System.out.println(path.length());
            if (!path.isEmpty())
                System.out.println(path);
            return;
        }
        System.out.println("NO");
    }

    static int[] bfs(char[][] maze, int[] myPosition, ArrayList<int[]> monsters) {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        int dxs[][] = new int[][]{{0,1},{1,0},{0,-1},{-1,0}}; // R, D, L, U

        for (var monster : monsters) {
            q.offer(monster);
        }
        q.offer(myPosition);

        while(!q.isEmpty()) {
            var currentPosition = q.poll();
            var r = currentPosition[0];
            var c = currentPosition[1];

            var isMonster = maze[r][c] == 'M';
            if (!isMonster && exit(r, c, maze)) {
                return makePair(r, c);
            }

            for (int i = 0; i < dxs.length; ++i) {
                int newR = r + dxs[i][0];
                int newC = c + dxs[i][1];
                if (canWalk(maze, newR, newC)) {
                    if (isMonster) {
                        maze[newR][newC] = 'M';
                    } else {
                        maze[newR][newC] = indexToMovement(i);
                    }
                    q.offer(makePair(newR, newC));
                }
            }
        }

        return null;
    }

    static String backtrack(int[] exit, char[][] maze) {
        StringBuilder sb = new StringBuilder();

        var currentPosition = exit;
        while(maze[currentPosition[0]][currentPosition[1]] != 'A') {
            var r = currentPosition[0];
            var c = currentPosition[1];
            var cell = maze[r][c];
            sb.append(cell);

            var dx = backtrackMovementToDx(cell);
            currentPosition = makePair(r + dx[0], c + dx[1]);
        }
        return sb.reverse().toString();
    }

    static boolean exit(int r, int c, char[][] maze) {
        return (r == 0 || c == 0 || r == maze.length - 1 || c == maze[0].length - 1);
    }

    static int[] backtrackMovementToDx(char movement) {
        switch (movement) {
            case 'R': return makePair(0, -1);
            case 'D': return makePair(-1, 0);
            case 'L': return makePair(0, 1);
            default: return makePair(1, 0);
        }
    }

    static char indexToMovement(int index) {
        switch (index) {
            case 0: return 'R';
            case 1: return 'D';
            case 2: return 'L';
            default: return 'U';
        }
    }

    static boolean canWalk(char[][] maze, int r, int c) {
        if (r < 0 || c < 0 || r >= maze.length || c >= maze[0].length) return false;
        return maze[r][c] == '.';
    }

    static int[] makePair(int x, int y) {
        return new int[]{x,y};
    }

    static void printMaze(char[][] maze) {
        for (int i = 0; i < maze.length; ++i) {
            for (int j = 0; j < maze[0].length; ++j) {
                System.out.print(maze[i][j]);
            }
            System.out.println();
        }
    }
}
