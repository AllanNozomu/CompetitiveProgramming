// Problem: URI / beecrowd 1259
// https://judge.beecrowd.com/pt/problems/view/1259
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {

        int numbers = Integer.parseInt(bf.readLine().strip());

        var listaPares = new ArrayList<Integer>();
        var listaImpares = new ArrayList<Integer>();

        while(numbers-- > 0) {
            int number = Integer.parseInt(bf.readLine().strip());
            if (number % 2 == 0) 
                listaPares.add(number);
            else 
                listaImpares.add(number);
        }
        listaPares.sort((x, y) -> {
            return x - y;
        });
        listaImpares.sort((x, y) -> {
            return y - x;
        });
        for (int i : listaPares) {
            System.out.println(i);
        }
        for (int i : listaImpares) {
            System.out.println(i);
        }
    }
}