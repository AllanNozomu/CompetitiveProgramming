// Problem: URI / beecrowd 1241
// https://judge.beecrowd.com/pt/problems/view/1241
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
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {
        int cases = Integer.parseInt(bf.readLine());

        while(cases -- > 0) {
            final var words = bf.readLine().split(" ");

            if (endsWith(words[0], words[1])) {
                System.out.println("encaixa");
            } else {
                System.out.println("nao encaixa");
            }
        }
    }

    public static boolean endsWith(String a, String b) {
        if (b.length() > a.length()) return false;

        for (int i = 0 ; i < b.length(); ++i) {
            int bindex = b.length() - i - 1;
            int aindex = a.length() - i - 1;

            if (b.charAt(bindex) != a.charAt(aindex)) {
                return false;
            }
        }

        return true;
    }
}