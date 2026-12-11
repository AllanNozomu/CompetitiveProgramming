// Problem: URI / beecrowd 1015
// https://judge.beecrowd.com/pt/problems/view/1015
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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
        
        final var x = Stream.of(bf.readLine().split(" ")).map(Double::parseDouble).toArray(Double[]::new);
        final var y = Stream.of(bf.readLine().split(" ")).map(Double::parseDouble).toArray(Double[]::new);

        final var distance= Math.sqrt(Math.pow(x[1] - y[1], 2) + Math.pow(x[0] - y[0], 2));

        System.out.printf("%.4f\n", distance);
    }
}