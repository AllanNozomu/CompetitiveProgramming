// Problem: URI / beecrowd 1253
// https://judge.beecrowd.com/pt/problems/view/1253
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
            var cypher = bf.readLine();
            var distance = Integer.parseInt(bf.readLine());

            StringBuilder sb = new StringBuilder();
            for (char c : cypher.toCharArray()) {
                sb.append(distanceChar(c, distance)) ;
            }
            System.out.println(sb);
        }
    }

    public static char distanceChar(char c, int distance) {
        char newC = (char)(c - distance);
        if (newC < 'A') {
            newC = (char)(newC + 26); 
        }
        return newC;
    }
}