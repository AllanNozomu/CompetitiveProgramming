// Problem: URI / beecrowd 3526
// https://judge.beecrowd.com/pt/problems/view/3526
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
       
        final var numbers = Stream.of(bf.readLine().split(" "))
                .map(Integer::parseInt)
                .toArray(Integer[]::new);
        
        final var totalFood = numbers[0];
        final var perPerson = numbers[1];
        final var person = numbers[2];

        System.out.println((totalFood >= perPerson * (person + 1)) ? "SIM" : "NAO");
    
    }
}