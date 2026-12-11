// Problem: CSES 1193
// https://cses.fi/problemset/task/1193
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.stream.Stream;
 
public class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {
        
        var input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        char[][] graph = new char[input[0]][input[1]];

        for (int i = 0; i < input[0]; ++i) {
            String line = bf.readLine();
            for (int j = 0; j < line.length(); ++j) {
                graph[i][j] = line.charAt(j);
            }
        }

        boolean visited[][] = new boolean[input[0]][input[1]];
        for (int i = 0; i < input[0]; ++i) {
            for (int j = 0; j < input[1]; ++j) {
                if (graph[i][j] == 'A' && !visited[i][j]) {
                    String path = bfs(i, j, graph, visited);
                    if (!path.equals("")) {
                        System.out.println("YES");
                        System.out.println(path.length());
                        System.out.println(path);
                        return;
                    }
                }
            }
        }
        System.out.println("NO");
    }

    static String bfs(int x, int y, char[][] graph, boolean visited[][]) {

        Queue<Entry<Entry<Integer, Integer>, Character>> q = new LinkedList<Entry<Entry<Integer, Integer>, Character>>();

        char[][] traceback = new char[graph.length][graph[0].length];

        q.add(Map.entry(Map.entry(x, y), 'A'));
        visited[x][y] = true;
        traceback[x][y] = 'A';

        while(!q.isEmpty()) {
            var curr = q.poll();
            var currX = curr.getKey().getKey();
            var currY = curr.getKey().getValue();
            var path = curr.getValue();
            traceback[currX][currY] = path;

            if (graph[currX][currY] == 'B') return path(currX, currY, traceback);



            if (canVisit(currX, currY - 1, graph, visited)) {
                visited[currX][currY - 1] = true;
                q.add(Map.entry(Map.entry(currX, currY - 1), 'L'));
            }
            if (canVisit(currX, currY + 1, graph, visited)) {
                visited[currX][currY + 1] = true;
                q.add(Map.entry(Map.entry(currX, currY + 1), 'R'));
            }
            if (canVisit(currX - 1, currY, graph, visited)) {
                visited[currX - 1][currY] = true;
                q.add(Map.entry(Map.entry(currX - 1, currY), 'U'));
            }
            if (canVisit(currX + 1, currY, graph, visited)) {
                visited[currX + 1][currY] = true;
                q.add(Map.entry(Map.entry(currX + 1, currY), 'D'));
            }

        }
        return "";
    }

    static String path(int x, int y, char[][] traceback) {
        StringBuilder sb = new StringBuilder();

        while(traceback[x][y] != 'A') {
            var c = traceback[x][y];
            sb.append(c);
            switch (c) {
                case 'U': x++; break;
                case 'D': x--; break;
                case 'L': y++; break;
                case 'R': y--; break;
            }
        }

        return sb.reverse().toString();
    }

    static boolean inbounds(int x, int y, char[][] graph) {
        return x >= 0 && y >= 0 && x < graph.length && y < graph[0].length;
    }

    static boolean canVisit(int x, int y, char[][] graph, boolean[][] visited) {
        if (!inbounds(x, y, graph)) return false;
        return !visited[x][y] && graph[x][y] != '#';
    }
}