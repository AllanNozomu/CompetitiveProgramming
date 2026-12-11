// Problem: URI / beecrowd 1107
// https://judge.beecrowd.com/pt/problems/view/1107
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
        
        var dimensions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(dimensions[0] == 0 && dimensions[1] == 0)) {

            var blocks = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            var differences = new int[dimensions[1]];
            for (int i = 0 ; i < blocks.length; ++i) {
                differences[i] = dimensions[0] - blocks[i];
            }
            int total = 0;
            int previousDiff = 0;
            for (int i = 0; i < blocks.length; ++i) {
                int step = differences[i] - previousDiff;
                if (step < 0) {
                    total += Math.abs(step);
                }
                previousDiff = differences[i];
            }
            total += previousDiff;
            System.out.println(total);

            dimensions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }
}