// Problem: CSES 1192
// https://cses.fi/problemset/task/1192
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
        int rooms = 0;
        for (int i = 0; i < input[0]; ++i) {
            for (int j = 0; j < input[1]; ++j) {
                if (graph[i][j] == '.' && !visited[i][j]) {
                    bfs(i, j, graph, visited);
                    rooms ++;
                }
            }
        }
        System.out.println(rooms);
    }

    static void bfs(int x, int y, char[][] graph, boolean visited[][]) {

        Queue<Entry<Integer, Integer>> q = new LinkedList<Entry<Integer, Integer>>();

        q.add(Map.entry(x, y));
        visited[x][y] = true;

        while(!q.isEmpty()) {
            var curr = q.poll();
            var currX = curr.getKey();
            var currY = curr.getValue();

            checkAddQueue(currX + 1, currY, graph, visited, q);
            checkAddQueue(currX - 1, currY, graph, visited, q);
            checkAddQueue(currX, currY + 1, graph, visited, q);
            checkAddQueue(currX, currY - 1, graph, visited, q);
        }
    }

    static boolean inbounds(int x, int y, char[][] graph) {
        return x >= 0 && y >= 0 && x < graph.length && y < graph[0].length;
    }

    static void checkAddQueue(int x, int y, char[][] graph, boolean[][] visited, Queue<Entry<Integer, Integer>> q) {
        if (!inbounds(x, y, graph)) return ;
        if (visited[x][y]) return ;
        if (graph[x][y] != '.') return ;
        
        visited[x][y] = true;
        q.add(Map.entry(x, y));
    }
}