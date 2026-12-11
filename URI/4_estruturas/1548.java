// Problem: URI / beecrowd 1548
// https://judge.beecrowd.com/pt/problems/view/1548
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {
    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    record Student(int grade, int position) implements Comparable<Student> {

        @Override
        public int compareTo(Main.Student s) {
            return s.grade - this.grade;
        }

    }

    public static void main(String[] args) throws IOException {

        int cases = Integer.parseInt(bf.readLine().strip());
        while(cases-- > 0) {
            int n = Integer.parseInt(bf.readLine().strip());
            var grades = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            
            var students = new ArrayList<Student>();
            for (int i = 0 ; i < grades.length; ++i) {
                students.add(new Student(grades[i], i));
            }

            students.sort(Student::compareTo);
            int changes = 0;
            for (int i = 0 ; i < students.size(); ++i) {
                if (i == students.get(i).position()) changes++;
            }
            System.out.println(changes);
        }
    }
}