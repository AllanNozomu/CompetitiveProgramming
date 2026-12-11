// Problem: URI / beecrowd 1069
// https://judge.beecrowd.com/pt/problems/view/1069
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

        int cases = Integer.parseInt(bf.readLine().strip());

        while(cases -- > 0) {
            String raw = bf.readLine();

            int openCounter = 0;
            int diamonds = 0;
            for (char c : raw.toCharArray()) {
                if (c == '<') openCounter++;
                if (c == '>' && openCounter > 0) {
                    openCounter--;
                    diamonds++;
                }
            }
            System.out.println(diamonds);
        }
    }
}