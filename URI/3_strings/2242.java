// Problem: URI / beecrowd 2242
// https://judge.beecrowd.com/pt/problems/view/2242
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * IMPORTANT:
 * O nome da classe deve ser "Main" para que a sua solução execute
 * Class name must be "Main" for your solution to execute
 * El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {

        String risada = bf.readLine();
        String newR = "";
        String newReverse = "";
        for (int i = 0; i < risada.length(); ++i) {
            char c = risada.charAt(i);
            if (vogal(c)) {
                newR += c;
                newReverse = c + newReverse;
            }
        }
        System.out.println(newR.contentEquals(newReverse) ? "S" : "N");
    }

    public static boolean vogal(char c) {
        switch (c) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                return true;

            default:
                return false;
        }
    }
}