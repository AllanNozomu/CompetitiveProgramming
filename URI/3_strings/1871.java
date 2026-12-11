// Problem: URI / beecrowd 1871
// https://judge.beecrowd.com/pt/problems/view/1871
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

        Integer[] nums;
        nums = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while (nums[0] != 0 && nums[1] != 0) {
            final var sum = (nums[0] + nums[1]) + "";
            var result = "";
            for (int i = 0 ; i < sum.length(); ++i) {
                final char c = sum.charAt(i);
                if (c == '0') continue;
                result += c;
            }

            System.out.println(result);
        
            nums = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }
}