// Problem: URI / beecrowd 1009
// https://judge.beecrowd.com/pt/problems/view/1009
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

        br.readLine();
        double salary = Double.parseDouble(br.readLine());
        double totalSales = Double.parseDouble(br.readLine());

        System.out.printf("TOTAL = R$ %.2f", salary + 0.15 * totalSales);
        System.out.println();
 
    }
 
}