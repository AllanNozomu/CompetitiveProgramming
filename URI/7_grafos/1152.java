// Problem: URI / beecrowd 1152
// https://judge.beecrowd.com/pt/problems/view/1152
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


    record Route(int start, int end, int meters) implements Comparable<Route>{

        @Override
        public int compareTo(Route route) {
            return this.meters - route.meters;
        }
    }

    public static void main(String[] args) throws IOException {

        var inputs = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        while(!(inputs[0] == 0 && inputs[1] == 0)) {
            int[] routeSet = new int[inputs[0]];
            for (int i = 0 ; i < inputs[0]; ++i) {
                routeSet[i] = -1;
            }

            var queueOfRoutes = new PriorityQueue<Route>();
            int totalMeters = 0;
            for (int i = 0 ; i < inputs[1]; ++i) {
                var route = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                queueOfRoutes.add(new Route(route[0], route[1], route[2]));
                totalMeters += route[2];
            }

            int meters = 0;
            while(!queueOfRoutes.isEmpty()) {
                var curr = queueOfRoutes.poll();
                if (isDisjoint(curr, routeSet)) {
                    meters += curr.meters;
                    join(curr, routeSet);
                }
            }
            System.out.println(totalMeters - meters);

            inputs = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }

    public static boolean isDisjoint(Route route, int[] routeSet) {
        int indexS = getIndex(route.start, routeSet);
        int indexE = getIndex(route.end, routeSet);

        if (indexS == -1 || indexE == -1) return true;
        return indexS != indexE;
    }

    public static int getIndex(int city, int[] routeSet) {
        if (routeSet[city] == -1) return -1;

        int index = routeSet[city];
        while(index != routeSet[index]) index = routeSet[index];

        return index;
    }

    public static void join(Route route, int[] routeSet) {
        if (routeSet[route.start] == -1) routeSet[route.start] = route.start;
        if (routeSet[route.end] == -1) routeSet[route.end] = route.end;

        int indexS = getIndex(route.start, routeSet);
        int indexE = getIndex(route.end, routeSet);

        int minIndex = Math.min(indexS, indexE);
        int maxIndex = Math.max(indexS, indexE);

        routeSet[maxIndex] = minIndex;
    }
}