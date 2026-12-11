// Problem: URI / beecrowd 1002
// https://judge.beecrowd.com/pt/problems/view/1002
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
        double pi = 3.14159;

        double radius = Double.parseDouble(br.readLine());

        System.out.printf("A=%.4f", radius * radius * pi);
        System.out.println();
 
    }
 
}