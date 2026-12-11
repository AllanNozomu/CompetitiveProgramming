// Problem: URI / beecrowd 1005
// https://judge.beecrowd.com/pt/problems/view/1005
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

        double a = Double.parseDouble(br.readLine());
        double b = Double.parseDouble(br.readLine());

        double media = (3.5 * a + 7.5 * b) / 11;

        System.out.printf("MEDIA = %.5f", media);
        System.out.println();
 
    }
 
} 

