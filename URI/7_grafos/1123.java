// Problem: URI / beecrowd 1123
// https://judge.beecrowd.com/pt/problems/view/1123
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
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

    record QueueEntry (int city, int cost) implements Comparable<QueueEntry>{

        public int compareTo(QueueEntry q) {
            return cost - q.cost;
        }
    }

    public static void main(String[] args) throws IOException {
        var inputs = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(inputs[0] == 0 && inputs[1] == 0 && inputs[2] == 0 && inputs[3] == 0)) {
            var graph = new HashMap<Integer, HashMap<Integer, Integer>>();
            for (int i = 0 ; i < inputs[0]; ++i) {
                graph.put(i, new HashMap<>());
            }

            for (int i = 0 ; i < inputs[1]; ++i) {
                var road = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                graph.get(road[0]).put(road[1], road[2]);
                graph.get(road[1]).put(road[0], road[2]);
            }
            
            int[] mainRoadCosts = mainRoadCosts(graph, inputs[2] - 1);
            int totalCost = djkistraOffroad(graph, mainRoadCosts, inputs[3], inputs[2] - 1);
            System.out.println(totalCost);

            inputs = Stream.of(bf.readLine().strip().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }

    public static int[] mainRoadCosts(HashMap<Integer, HashMap<Integer, Integer>> graph, int end) {
        int[] costs = new int[end + 1];
        for (int i = end - 1; i >= 0; i--) {
            costs[i] = costs[i + 1] + graph.get(i).get(i + 1);
        }
        return costs;
    }

    public static int djkistraOffroad(HashMap<Integer, HashMap<Integer, Integer>> graph, int[] mainRoadCosts, int start, int end) {
        if (start == end) return 0;

        var q = new PriorityQueue<QueueEntry>();
        var visited = new HashSet<Integer>();
        q.add(new QueueEntry(start, 0));
        


        while(!q.isEmpty()) {
            var curr = q.poll();
            if (curr.city == end) {
                return curr.cost;
            }
            if (visited.contains(curr.city)) continue;
            visited.add(curr.city);

            for (var road : graph.get(curr.city).entrySet()) {
                var roadCity = road.getKey();
                var tax = road.getValue();

                if (!visited.contains(roadCity)) {
                    if (roadCity <= end) {
                        var costMainRoad = mainRoadCosts[roadCity];
                        q.add(new QueueEntry(end, curr.cost + tax + costMainRoad));
                    } else {
                        q.add(new QueueEntry(roadCity, curr.cost + tax));
                    }
                }
            }
        }

        return -1;
    }
}