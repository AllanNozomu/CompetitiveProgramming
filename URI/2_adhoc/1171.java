// Problem: URI / beecrowd 1171
// https://judge.beecrowd.com/pt/problems/view/1171
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {
        
        var cases = Integer.parseInt(bf.readLine().strip());
        int[] counter = new int[2001];
        var numbers = new HashSet<Integer>();

        while (cases-- > 0){
            int n = Integer.parseInt(bf.readLine().strip());
            counter[n]++;
            numbers.add(n);
        }

        numbers.stream().sorted().forEach(x -> {
            System.out.println(x + " aparece " + counter[x] + " vez(es)");
        });
    }
}