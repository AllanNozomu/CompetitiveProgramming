// Problem: URI / beecrowd 2709
// https://judge.beecrowd.com/pt/problems/view/2709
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
    static BufferedReader bf;
 
    public static void main(String[] args) throws IOException {
        bf = new BufferedReader(new InputStreamReader(System.in));
        
        String line;
        while ((line = bf.readLine()) != null) {
            solve(parseSanitize(line));
        }
    }

    public static void solve(int n) throws IOException {
        int[] coins = new int[n];

        for (int i = n; i > 0; i--) {
            coins[i - 1] = parseSanitize(bf.readLine());
        }

        int jump = parseSanitize(bf.readLine());
        int sum = 0;

        for (int i = 0; i < n; i += jump) {
            sum += coins[i];
        }

        if (isPrime(sum)) {
            System.out.println("You’re a coastal aircraft, Robbie, a large silver aircraft.");
        }
        else
            System.out.println("Bad boy! I’ll hit you.");
    }

    public static int parseSanitize(String num) {
        for (int i = num.length(); i >=0; i--) {
            if (Character.isDigit(num.charAt(i - 1))) {
                return Integer.parseInt(num.substring(0, i));
            }
        }
        return Integer.parseInt(num);
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(n) + 1; i += 2){
            if (n % i == 0) return false;
        }
        return true;
    }
}