// Problem: URI / beecrowd 1281
// https://judge.beecrowd.com/pt/problems/view/1281
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
 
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

        while(cases -- > 0) {
            int items = Integer.parseInt(bf.readLine());

            var priceMap = new HashMap<String, Double>(items);
            for (int i = 0; i < items; ++i) {
                var priceInfo = bf.readLine().split(" ");
                priceMap.put(priceInfo[0], Double.parseDouble(priceInfo[1]));
            }

            int shoppingItems = Integer.parseInt(bf.readLine());
            double cost = 0;
            for (int i = 0; i < shoppingItems; ++i) {
                var shoppingInfo = bf.readLine().split(" ");
                cost += Integer.parseInt(shoppingInfo[1]) * priceMap.getOrDefault(shoppingInfo[0], 0d);
            }
            System.out.printf("R$ %.2f\n", cost);
        }
    }
}