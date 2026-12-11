// Problem: URI / beecrowd 2399
// https://judge.beecrowd.com/pt/problems/view/2399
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
        
        var n = Integer.parseInt(bf.readLine());
        var mines = new int[n];

        for (int i = 0 ; i < n; ++i) {
            var mine = Integer.parseInt(bf.readLine());
            mines[i] = mine;
        }
        for (int i = 0; i < n; ++i) {
            int totalMines = getMine(mines, i) + getMine(mines, i-1) + getMine(mines, i+1);
            System.out.println(totalMines);
        }
    }

    static int getMine(int[] mines, int position) {
        if (position >= 0 && position < mines.length) {
            return mines[position];
        }
        return 0;
    }
}