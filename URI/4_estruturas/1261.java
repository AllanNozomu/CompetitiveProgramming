// Problem: URI / beecrowd 1261
// https://judge.beecrowd.com/pt/problems/view/1261
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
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

        var inputs = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        var salaryMap = new HashMap<String, Integer>();
        for (int i = 0; i < inputs[0]; ++i) {
            var salaryInformation = bf.readLine().split(" ");
            salaryMap.put(salaryInformation[0], Integer.parseInt(salaryInformation[1]));
        }

        for (int i = 0; i < inputs[1]; ++i) {
            String description = bf.readLine();
            int salary = 0;
            while(!description.contains(".")) {
                for (String word : description.split(" ")) {
                    salary += salaryMap.getOrDefault(word, 0);
                }
                description = bf.readLine();
            }
            System.out.println(salary);
        }
    }
}