// Problem: URI / beecrowd 1087
// https://judge.beecrowd.com/pt/problems/view/1087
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
 
    public static void main(String[] args) throws IOException {
        var positions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(positions[0] != 0 && positions[1] != 0 && positions[2] != 0 && positions[3] != 0) {
            if (positions[0] == positions[2] && positions[1] == positions[3]) {
                System.out.println(0);
            } else if (positions[0] == positions[2] || positions[1] == positions[3]) {
                System.out.println(1);
            } else if (positions[0] + positions[1] == positions[2] + positions[3]){
                System.out.println(1);
            } else if (positions[0] - positions[1] == positions[2] - positions[3]) {
                System.out.println(1);
            } else {
                System.out.println(2);
            }

            positions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
       
    }
}