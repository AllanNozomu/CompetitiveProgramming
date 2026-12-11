// Problem: URI / beecrowd 1244
// https://judge.beecrowd.com/pt/problems/view/1244
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
 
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
            var words = new ArrayList<String>();
            for (var word : bf.readLine().split(" ")) {
                words.add(word);
            }
            Collections.sort(words, (x, y) -> y.length() - x.length());
            System.out.println(String.join(" ", words));
        }
    }
}