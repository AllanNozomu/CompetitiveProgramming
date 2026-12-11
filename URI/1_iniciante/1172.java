// Problem: URI / beecrowd 1172
// https://judge.beecrowd.com/pt/problems/view/1172
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {

        for (int i = 0; i < 10; ++i) {
            int n = Integer.parseInt(bf.readLine());
            if (n <= 0) {
                System.out.println("X[%d] = %d".formatted(i, 1));
            } else {
                System.out.println("X[%d] = %d".formatted(i, n));
            }
        }
    }
}