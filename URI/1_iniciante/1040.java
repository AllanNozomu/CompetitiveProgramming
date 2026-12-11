// Problem: URI / beecrowd 1040
// https://judge.beecrowd.com/pt/problems/view/1040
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

        final var numbers = Stream.of(bf.readLine().split(" ")).map(Double::parseDouble).toArray(Double[]::new);
        var media = (numbers[0] * 2 + numbers[1] * 3 + numbers[2] * 4 + numbers[3]) / (2 + 3 + 4 + 1);
        media = Math.floor(media * 10) / 10.0;

        System.out.printf("Media: %.1f\n", media);
        if (media >= 7) {
            System.out.println("Aluno aprovado.");
        } else if (media < 5) {
            System.out.println("Aluno reprovado.");
        } else {
            System.out.println("Aluno em exame.");

            final var notaExame = Double.parseDouble(bf.readLine());
            var novaMedia = (media + notaExame) / 2;
            novaMedia = Math.floor(novaMedia * 10) / 10.0;

            System.out.printf("Nota do exame: %.1f\n", notaExame);
            if (novaMedia < 5) {
                System.out.println("Aluno reprovado.");
            } else {
                System.out.println("Aluno aprovado.");
            }
            System.out.printf("Media final: %.1f", novaMedia);

            System.out.println();
        }
    }

}