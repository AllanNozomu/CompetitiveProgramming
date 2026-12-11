// Problem: URI / beecrowd 1013
// https://judge.beecrowd.com/pt/problems/view/1013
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
 
    public static void main(String[] args) throws IOException {
 
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        final var result = Stream.of(bf.readLine().split(" "))
            .map(Integer::parseInt)
            .reduce(0, (x, y) -> {
                return maiorAB(x, y);
            });

        System.out.printf("%d eh o maior", result);
        System.out.println();
    }

    public static int maiorAB(int a, int b) {
        return (a + b + Math.abs(a - b)) / 2;
    }
}