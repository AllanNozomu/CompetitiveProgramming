// Problem: URI / beecrowd 1028
// https://judge.beecrowd.com/pt/problems/view/1028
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

        while(cases -- > 0) {
            var numbers = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            System.out.println(gcd(numbers[0], numbers[1]));
        }
    }

    static int gcd(int a, int b) {
        while(b != 0) {
            int res = a % b;
            a = b;
            b = res;
        }
        return a;
    }
}