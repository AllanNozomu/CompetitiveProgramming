// Problem: URI / beecrowd 1010
// https://judge.beecrowd.com/pt/problems/view/1010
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

        String[] firstElements = br.readLine().split(" ");
        String[] secondElements = br.readLine().split(" ");

        Double total = 0.0;
        total += Integer.parseInt(firstElements[1]) * Double.parseDouble(firstElements[2]);
        total += Integer.parseInt(secondElements[1]) * Double.parseDouble(secondElements[2]);

        System.out.printf("VALOR A PAGAR: R$ %.2f", total);
        System.out.println();
    }
 
}