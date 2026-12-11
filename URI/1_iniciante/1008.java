// Problem: URI / beecrowd 1008
// https://judge.beecrowd.com/pt/problems/view/1008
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

        int id = Integer.parseInt(br.readLine());
        int hours = Integer.parseInt(br.readLine());
        double perHour = Double.parseDouble(br.readLine());

        System.out.println("NUMBER = " + id);
        System.out.printf("SALARY = U$ %.2f", hours * perHour);
        System.out.println();
 
    }
 
}