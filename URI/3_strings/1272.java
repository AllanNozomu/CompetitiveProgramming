// Problem: URI / beecrowd 1272
// https://judge.beecrowd.com/pt/problems/view/1272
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

        int cases = Integer.parseInt(bf.readLine());

        while (cases -- > 0) {
            final String response = Stream.of(bf.readLine().split(" "))
            .map(String::strip)
            .filter(x -> !x.isEmpty())
            .map(x -> "" + x.charAt(0))
            .reduce("", (a,b) -> a+b);

            System.out.println(response);
        }
    }
}