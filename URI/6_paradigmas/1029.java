// Problem: URI / beecrowd 1029
// https://judge.beecrowd.com/pt/problems/view/1029
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {

        int cases = Integer.parseInt(bf.readLine());

        while (cases -- > 0) {
            int n = Integer.parseInt(bf.readLine().strip());

            int fib = fib(n);
            int fibCalls = fibCalls(n);

            System.out.printf("fib(%d) = %d calls = %d\n", n, fibCalls, fib);
        }
    }

    public static int fib(int n) {
        switch (n) {
            case 0:
                return 0;
            case 1:
                return 1;
        }
        return fib(n-1) + fib(n-2);
    }

    public static int fibCalls(int n) {
        switch (n) {
            case 0:
                return 0;
            case 1:
                return 0;
        }
        return fibCalls(n-1) + fibCalls(n-2) + 2;
    }
}