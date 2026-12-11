// Problem: URI / beecrowd 1255
// https://judge.beecrowd.com/pt/problems/view/1255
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
            int[] counter = new int[26];
            int maxFrequency = 0;

            var text = bf.readLine();
            for (char c : text.toCharArray()) {
                char normalized = normalize(c);
                if (normalized == 0) continue;
                counter[normalized - 'a']++;
                maxFrequency = Math.max(maxFrequency, counter[normalized - 'a']);
            }
            if (maxFrequency > 0) {
                for (int i = 0; i < counter.length; ++i) {
                    if (counter[i] == maxFrequency) System.out.printf("%c", 'a' + i);
                }
            }
            System.out.println();
        }
    }

    public static char normalize(char c) {
        if (c >= 'a' && c <= 'z') return c;
        if (c >= 'A' && c <= 'Z') return (char)(c - 'A' + 'a');
        return 0;
    }
}