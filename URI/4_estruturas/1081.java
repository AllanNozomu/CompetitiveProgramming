// Problem: URI / beecrowd 1081
// https://judge.beecrowd.com/pt/problems/view/1081
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {

        int cases = Integer.parseInt(bf.readLine().strip());

        for(int c = 0; c < cases; ++c) {
            var graphInputs = bf.readLine().split(" ");
            int n = Integer.parseInt(graphInputs[0]);
            int e = Integer.parseInt(graphInputs[1]);

            boolean[][] graph = new boolean[n][n];
            for (int i = 0; i < e; ++i) {
                var edgeInputs = bf.readLine().split(" ");
                int start = Integer.parseInt(edgeInputs[0]);
                int end = Integer.parseInt(edgeInputs[1]);
                graph[start][end] = true;
            }
            boolean[] visited = new boolean[n];

            StringBuilder sb = new StringBuilder();

            sb.append(String.format("Caso %d:\n", c + 1));
            for (int i = 0; i < n; ++i) {
                if (!visited[i]) {
                    boolean hasEdges = dfs(graph, visited, i, 1, sb);
                    if (hasEdges)
                        sb.append("\n");
                }
            }
            System.out.print(sb);
        }
    }

    public static boolean dfs(boolean[][] graph, boolean[] visited, int index, int level, StringBuilder sb) {
        visited[index] = true;
        boolean hasEdges = false;
        for (int i = 0; i < graph.length; ++i) {
            if (graph[index][i]) {
                padEmptySpace(level, sb);
                if (!visited[i]) {
                    sb.append(String.format("%d-%d pathR(G,%d)\n", index, i, i));
                    dfs(graph, visited, i, level + 1, sb);
                } else {
                    sb.append(String.format("%d-%d\n", index, i));
                }
                hasEdges = true;
            }
        }
        return hasEdges;
    }

    public static void padEmptySpace(int level, StringBuilder sb) {
        while(level > 0) {
            sb.append("  ");
            level--;
        }
    }
}