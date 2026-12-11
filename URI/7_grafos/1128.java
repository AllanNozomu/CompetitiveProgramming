// Problem: URI / beecrowd 1128
// https://judge.beecrowd.com/pt/problems/view/1128
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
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
        var input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(input[0] == 0 && input[1] == 0)) {
            var goGraph = new HashMap<Integer, HashSet<Integer>>();
            var backGraph = new HashMap<Integer, HashSet<Integer>>();

            for (int i = 0; i < input[0]; ++i) {
                goGraph.put(i, new HashSet<>());
                backGraph.put(i, new HashSet<>());
            }

            for (int i = 0; i < input[1]; i++) {
                var road = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                road[0]--;
                road[1]--;
                if (road[2] == 2) {
                    goGraph.get(road[0]).add(road[1]);
                    goGraph.get(road[1]).add(road[0]);
                    backGraph.get(road[0]).add(road[1]);
                    backGraph.get(road[1]).add(road[0]);
                } else {
                    goGraph.get(road[0]).add(road[1]);
                    backGraph.get(road[1]).add(road[0]);
                }
            }

            input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

            if (bfsReachAll(goGraph) && bfsReachAll(backGraph)) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        }
    }

    public static boolean bfsReachAll(HashMap<Integer, HashSet<Integer>> graph) {
        var q = new ArrayDeque<Integer>();
        var visited = new HashSet<Integer>();
        q.push(0);
        visited.add(0);

        while(!q.isEmpty()) {
            var curr = q.poll();
            
            for (var neigh : graph.get(curr)) {
                if (!visited.contains(neigh)) {
                    q.offer(neigh);
                    visited.add(neigh);
                }
            }
        }
        return visited.size() == graph.size();
    }
}