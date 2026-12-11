// Problem: URI / beecrowd 1076
// https://judge.beecrowd.com/pt/problems/view/1076
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

    record Pair<A> (A first, A second) {}

    public static void main(String[] args) throws IOException {
        int cases = Integer.parseInt(bf.readLine());

        while(cases -- > 0) {
            int start = Integer.parseInt(bf.readLine());
            var mazeDim = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            var mazePath = new HashSet<Pair<Integer>>();

            for (int i = 0; i < mazeDim[1]; ++i) {
                var path = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
                mazePath.add(new Pair<>(path[0], path[1]));
                mazePath.add(new Pair<>(path[1], path[0]));
            }

            System.out.println(mazePath.size());
        }
    }

}