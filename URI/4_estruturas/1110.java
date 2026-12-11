// Problem: URI / beecrowd 1110
// https://judge.beecrowd.com/pt/problems/view/1110
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {

        int total = Integer.parseInt(bf.readLine().strip());
        while(total > 0) {
            var deck = new LinkedList<Integer>();
            for (int i = 0; i < total; ++i) {
                deck.add(i + 1);
            }

            var discarded = new LinkedList<String>();
            while(deck.size() > 1) {
                discarded.add(deck.poll().toString());
                deck.add(deck.poll());
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Discarded cards: ");
            sb.append(String.join(", ", discarded));
            sb.append("\nRemaining card: ");
            sb.append(deck.poll());
            System.out.println(sb);

            total = Integer.parseInt(bf.readLine().strip());
        }
    }
}