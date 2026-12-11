// Problem: URI / beecrowd 1042
// https://judge.beecrowd.com/pt/problems/view/1042
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.stream.Collectors;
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

        var numbers = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).collect(Collectors.toList());
        String res1 = "";
        for (int num : numbers) res1 += num + "\n";

        String res2 = "";
        Collections.sort(numbers);
        for (int num : numbers) res2 += num + "\n";

        System.out.print(res2 + "\n" + res1);
    }
}