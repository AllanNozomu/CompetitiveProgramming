// Problem: URI / beecrowd 1045
// https://judge.beecrowd.com/pt/problems/view/1045
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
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

        var n = Stream.of(bf.readLine().split(" ")).map(Double::parseDouble).toArray(Double[]::new);
        Arrays.sort(n, Collections.reverseOrder());


        if (n[0] >= n[1] + n[2]) {
            System.out.println("NAO FORMA TRIANGULO");
            return;
        } 
        if (equals(n[0] * n[0], n[1] * n[1] + n[2] * n[2])) {
            System.out.println("TRIANGULO RETANGULO");
        }  
        if (n[0] * n[0] > n[1] * n[1] + n[2] * n[2]) {
            System.out.println("TRIANGULO OBTUSANGULO");
        }  
        if (n[0] * n[0] < n[1] * n[1] + n[2] * n[2]) {
            System.out.println("TRIANGULO ACUTANGULO");
        }  
        if (equals(n[0], n[1]) && equals(n[2], n[1])) {
            System.out.println("TRIANGULO EQUILATERO");
        } else if (equals(n[0], n[1]) || equals(n[2], n[1])) {
            System.out.println("TRIANGULO ISOSCELES");
        }
    }
    static boolean equals(double a, double b) {
        double EPSILON = 1e-9;
        return Math.abs(a - b) < EPSILON;
    }
}

