// Problem: URI / beecrowd 1025
// https://judge.beecrowd.com/pt/problems/view/1025
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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
        var input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        int n = 1;
        StringBuilder sb = new StringBuilder();

        while(!(input[0] == 0 && input[1] == 0)) {
            int[] marbles = new int[input[0]];
            for (int i = 0; i < input[0]; ++i) {
                marbles[i] = Integer.parseInt(bf.readLine());
            }
            Arrays.sort(marbles);

            sb.append("CASE# ").append(n).append(":\n");
            for (int i = 0; i < input[1]; ++i) {
                int target = Integer.parseInt(bf.readLine());
                int pos = lowerBound(target, marbles);
                if (pos < marbles.length && marbles[pos] == target) {
                    sb.append(target).append(" found at ").append(pos+1).append("\n");
                } else {
                    sb.append(target).append(" not found\n");
                }
            }
            n++;
            input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
        System.out.print(sb);
    }

    public static int lowerBound(int target, int[] marbles) {
        int left = 0;
        int right = marbles.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (marbles[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}