// Problem: URI / beecrowd 1082
// https://judge.beecrowd.com/pt/problems/view/1082
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int cases = Integer.parseInt(bf.readLine());

        for(int ncase = 0; ncase < cases; ++ncase) {
            var graphInputs = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            var graph = new HashMap<Integer, HashSet<Integer>>();
            
            for (int i = 0; i < graphInputs[0]; ++i) {
                graph.put(i, new HashSet<>());
            }

            while (graphInputs[1]-- > 0) {
                var edge = Stream.of(bf.readLine().split(" ")).map(x -> x.charAt(0)).toArray(Character[]::new);
                int start = charToInt(edge[0]);
                int end = charToInt(edge[1]);

                graph.get(start).add(end);
                graph.get(end).add(start);
            }

            var visited = new HashSet<Integer>();
            StringBuilder sb = new StringBuilder();
            sb.append("Case #").append(ncase + 1).append(":\n");
            int counter = 0;

            for (int i = 0; i < graphInputs[0]; ++i) {
                if (!visited.contains(i)) {
                    sb.append(getGraphComponents(i, graph, visited)).append("\n");
                    counter++;
                }
            }
            sb.append(counter).append(" connected components\n");
            System.out.println(sb);
        }
    }

    static String getGraphComponents(int index, HashMap<Integer, HashSet<Integer>> graph, HashSet<Integer> visited) {
        var queue = new LinkedList<Integer>();
        var components = new HashSet<String>();

        queue.add(index);
        visited.add(index);
        while(!queue.isEmpty()) {
            var current = queue.poll();

            components.add(intToString(current));

            for (var neigh : graph.get(current)) {
                if (!visited.contains(neigh)) {
                    queue.add(neigh);
                    visited.add(neigh);
                }
            }
        }

        return String.join(",", components.stream().sorted().toList()) + ",";
    }

    static int charToInt(char c) {
        return (int)(c - 'a');
    }

    static String intToString(int c) {
        return (char)('a' + c) + "";
    }
}