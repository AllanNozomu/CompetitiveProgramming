// Problem: URI / beecrowd 1047
// https://judge.beecrowd.com/pt/problems/view/1047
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
 
    public static void main(String[] args) throws IOException {
 
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        final var num = Stream.of(bf.readLine().split(" "))
            .map(Integer::parseInt)
            .toArray(Integer[]::new);


        var hourDiff = num[2] - num[0];
        var minuteDiff = num[3] - num[1];

        if (hourDiff == 0 && minuteDiff == 0) {
            System.out.println("O JOGO DUROU 24 HORA(S) E 0 MINUTO(S)");
            return;
        }
        if (minuteDiff < 0) {
            if (hourDiff == 0) {
                System.out.printf("O JOGO DUROU 23 HORA(S) E %d MINUTO(S)\n", 60 + minuteDiff);
                return;
            }
            hourDiff--;
            minuteDiff = 60 + minuteDiff;
        }
        if (hourDiff < 0) {
            hourDiff = 24 + hourDiff;
        }
        System.out.printf("O JOGO DUROU %d HORA(S) E %d MINUTO(S)\n", hourDiff, minuteDiff);
    }
 
}