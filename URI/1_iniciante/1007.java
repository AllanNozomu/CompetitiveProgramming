// Problem: URI / beecrowd 1007
// https://judge.beecrowd.com/pt/problems/view/1007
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
 
    public static void main(String[] args) throws IOException {
 
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] numbers = new int[4];
        for (int i = 0 ; i < 4; ++i) {
            numbers[i] = Integer.parseInt(br.readLine());
        }
        int result = (numbers[0] * numbers[1] - numbers[2] * numbers[3]);

        System.out.println("DIFERENCA = " + result);
 
    }
 
}