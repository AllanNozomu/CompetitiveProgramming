// Problem: URI / beecrowd 1011
// https://judge.beecrowd.com/pt/problems/view/1011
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
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int radius = Integer.parseInt(bf.readLine());
        double volume = 3.14159 * radius * radius * radius * 4 / 3;

        System.out.printf("VOLUME = %.3f", volume);
        System.out.println();
    }
 
}