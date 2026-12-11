// Problem: URI / beecrowd 1014
// https://judge.beecrowd.com/pt/problems/view/1014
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
       
        final var km = Integer.parseInt(bf.readLine());
        final var gas = Double.parseDouble(bf.readLine());

        final var perLiter = km / gas;

        System.out.printf("%.3f km/l", perLiter);
        System.out.println();
        
    }
}