// Problem: URI / beecrowd 1238
// https://judge.beecrowd.com/pt/problems/view/1238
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
            System.out.println(combine(words[0], words[1]));
        }
    }

    public static String combine(String a, String b) {
        int minSize = Math.min(a.length(), b.length());
        String biggest;

        if (a.length() > b.length()) {
            biggest = a;
        } else if (b.length() > a.length()){
            biggest = b;
        } else {
            biggest = null;
        }

        StringBuilder res = new StringBuilder();
        int i;
        for (i = 0 ; i < minSize; ++i) {
            res.append(a.charAt(i)).append(b.charAt(i));
        }
        if (biggest == null) {
            return res.toString();
        }
        for (; i < biggest.length(); ++i) {
            res.append(biggest.charAt(i));
        }
        return res.toString();

    }
}