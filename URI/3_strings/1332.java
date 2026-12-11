// Problem: URI / beecrowd 1332
// https://judge.beecrowd.com/pt/problems/view/1332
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

        while (cases -- > 0) {
            var text = bf.readLine();
            System.out.println(defineNumber(text));
        }
    }

    public static int defineNumber(String text) {
        if (text.length() > 3) {
            return 3;
        }
        int counter1 = 0;

        switch (text.charAt(0)) {
            case 'o': counter1++; break;
        }

        switch (text.charAt(1)) {
            case 'n': counter1++; break;
        }

        switch (text.charAt(2)) {
            case 'e': counter1++; break;
        }

        if (counter1 >= 2) return 1;
        return 2;
    }
}