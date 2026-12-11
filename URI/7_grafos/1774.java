// Problem: URI / beecrowd 1774
// https://judge.beecrowd.com/pt/problems/view/1774
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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

    record Route (int cost, int start, int end) implements Comparable<Route> {

        @Override
        public int compareTo(Route route) {
            return this.cost - route.cost;
        }

    }

    public static void main(String[] args) throws IOException {
        
        var graphInputs = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        var routerSets = new int[graphInputs[0] + 1];
        var queueOfRoutes = new PriorityQueue<Route>();

        while(graphInputs[1] -- > 0) {
            var route = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            queueOfRoutes.add(new Route(route[2], route[0], route[1]));
        }

        int cost = 0;
        while(!queueOfRoutes.isEmpty()) {
            var currentRoute = queueOfRoutes.poll();

            if (isDisjoiintSet(currentRoute.start, currentRoute.end, routerSets)) {
                cost += currentRoute.cost;
                joinSets(currentRoute.start, currentRoute.end, routerSets);
            }
        }
        System.out.println(cost);
    }

    public static int getIndex(int route, int[] routerSets){
        if (routerSets[route] == 0) {
            return 0;
        }
        int index = route;
        while (index != routerSets[index]) {
            index = routerSets[index];
        }
        return index;
    }

    public static boolean isDisjoiintSet(int routerA, int routerB, int[] routerSets) {
        if (routerSets[routerA] == 0 || routerSets[routerB] == 0) {
            return true;
        }
        int indexA = getIndex(routerA, routerSets);
        int indexB = getIndex(routerB, routerSets);

        return indexA != indexB;
    }

    public static void joinSets(int routerA, int routerB, int[] routerSets) {
        int min = Math.min(routerA, routerB);
        int max = Math.max(routerA, routerB);

        if (routerSets[min] == 0) {
            routerSets[min] = min;
        }
        if (routerSets[max] == 0) {
            routerSets[max] = max;
        }
        int indexMax = max;
        while(indexMax != routerSets[indexMax]) {
            int aux = routerSets[indexMax];
            routerSets[indexMax] = min;
            indexMax = aux;
        }
        routerSets[indexMax] = min;
    }
}