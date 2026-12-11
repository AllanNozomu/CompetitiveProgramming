// Problem: URI / beecrowd 1060
// https://judge.beecrowd.com/pt/problems/view/1060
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

        var cases = Integer.parseInt(bf.readLine());

        while(cases-- > 0) {
            final var nums = Stream.of(bf.readLine().split(" ")).map(Double::parseDouble).toArray(Double[]::new);

            int popA = nums[0].intValue();
            int popB = nums[1].intValue();
            int anos = 0;

            while(popA <= popB && anos <= 100) {
                popA += popA * (nums[2] / 100);
                popB += popB * (nums[3] / 100);
                anos++;
            }
            if (anos > 100) {
                System.out.println("Mais de 1 seculo.");
            } else {
                System.out.println(anos + " anos.");
            }
        }
    }

}