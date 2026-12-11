// Problem: URI / beecrowd 1062
// https://judge.beecrowd.com/pt/problems/view/1062
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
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

        int trains = Integer.parseInt(bf.readLine().strip());

        while (trains > 0) {
            var order = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            
            while(order[0] != 0) {
                if (canDoTrainOrder(order)) {
                    System.out.println("Yes");
                } else {
                    System.out.println("No");
                }

                order = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            }
            System.out.println();
            trains = Integer.parseInt(bf.readLine().strip());
        }
    }

    public static boolean canDoTrainOrder(Integer[] order) {
        int totalTrains = order.length;

        Queue<Integer> trains = new LinkedList<Integer>();
        for (int i = 0; i < totalTrains; ++i) {
            trains.add(i + 1);
        }
        Stack<Integer> station = new Stack<Integer>();

        int trainCounter = 0;
        while(trainCounter < totalTrains) {
            var desiredTrain = order[trainCounter];
            if (trains.size() > 0 && trains.peek().equals(desiredTrain)) {
                trains.poll();
                trainCounter++;
            } else if (station.size() > 0 && station.peek().equals(desiredTrain)) {
                station.pop();
                trainCounter++;
            } else if (trains.size() == 0) {
                return false;
            } else {
                int currentTrain = trains.poll();
                station.add(currentTrain);
            }
        }
        return true;
    }
}