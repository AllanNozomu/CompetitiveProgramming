// Problem: URI / beecrowd 1024
// https://judge.beecrowd.com/pt/problems/view/1024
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
            var text = bf.readLine().toCharArray();
            for (int i = 0; i < text.length; ++i) {
                if (Character.isLetter(text[i])) {
                    text[i] = (char)((int)(text[i]) + 3);
                }
            }

            for (int i = 0;i < text.length / 2; ++i) {
                final char c = text[i];
                
                text[i] = text[text.length - 1 - i];
                text[text.length - 1 - i] = c;
            }

            for (int i = text.length / 2; i < text.length; ++i)
                    text[i] = (char)((int)(text[i]) - 1);

            System.out.println(String.valueOf(text));
        }
    }
}