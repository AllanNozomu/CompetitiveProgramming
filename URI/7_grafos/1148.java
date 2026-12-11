// Problem: URI / beecrowd 1148
// https://judge.beecrowd.com/pt/problems/view/1148
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
    static HashMap<Integer, HashMap<Integer, Integer>> graph;
    static boolean[] visited;


    record Pair<A, B>(A first, A second) {}
    
 
    public static void main(String[] args) throws IOException {

        var inputs = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(inputs[0] == 0 && inputs[1] == 0)) {

            graph = new HashMap<Integer, HashMap<Integer, Integer>>();
            
            for (int i = 1 ; i <= inputs[0]; ++i) {
                graph.put(i, new HashMap<>());
            }

            while(inputs[1] -- > 0) {
                var edge = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                var start = edge[0];
                var end = edge[1];
                var hours = edge[2];

                graph.get(start).put(end, hours);
                if (graph.get(end).containsKey(start)) {
                    // same country
                    graph.get(end).put(start, 0);
                    graph.get(start).put(end, 0);
                }
            }
            var n = Integer.parseInt(bf.readLine());
            while(n-- > 0) {
                visited = new boolean[inputs[0] + 1];

                var query = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                int res = solve(query[0], query[1]);
                if (res < 0) {
                    System.out.println("Nao e possivel entregar a carta");
                } else {
                    System.out.println(res);
                }
            }
            System.out.println();
            inputs = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }

    public static int solve(int start, int end) {
        
        PriorityQueue<Main.Pair<Integer, Integer>> pq = new PriorityQueue<Pair<Integer, Integer>>(
            (a, b) -> {
                return a.second - b.second;
            }
        );
        pq.add(new Pair<>(start, 0));

        while(!pq.isEmpty()){
            var current = pq.poll();
            if (!visited[current.first]){

                if (current.first == end) {
                    return current.second;
                }
                var neigh = graph.get(current.first);
                for (final var edge : neigh.entrySet()){
                    if (!visited[edge.getKey()])
                        pq.add(new Pair<>(edge.getKey(), edge.getValue() + current.second));
                }
                visited[current.first] = true;
            }
        }
        return -1;

    }
}