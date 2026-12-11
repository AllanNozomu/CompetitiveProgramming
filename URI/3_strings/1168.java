// Problem: URI / beecrowd 1168
// https://judge.beecrowd.com/pt/problems/view/1168
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Stream;
 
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
            final var number = bf.readLine().toCharArray();
            int sum = 0;
            for (final var c : number) {
                sum += getDigitLeds(c);
            }
            System.out.println(sum + " leds");
        }
    }

    public static int getDigitLeds(char c) {
        switch(c) {
            case '1': return 2;
            case '2': return 5;
            case '3': return 5;
            case '4': return 4;
            case '5': return 5;
            case '6': return 6;
            case '7': return 3;
            case '8': return 7;
            case '9': return 6;
            case '0': return 6;
            default:
                return 0;
        }
    }
}