// Problem: URI / beecrowd 1125
// https://judge.beecrowd.com/pt/problems/view/1125
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static class Pilot implements  Comparable<Pilot>{
        int id;
        int points;

        public Pilot(int id, int points) {
            this.id = id;
            this.points = points;
        }


        @Override
        public int compareTo(Main.Pilot pilot) {
            if (pilot.points == points) {
                return id - pilot.id;
            }
            return pilot.points - points;
        }
    }

    record Classification(int player, int position) implements Comparable<Classification> {

        @Override
        public int compareTo(Main.Classification classification) {
            return position - classification.position;
        }

    }

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException {
        
        var input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(input[0].equals(0) && input[1].equals(0))) {

            var runs = new ArrayList<List<Integer>>();
            for (int i = 0; i < input[0]; ++i) {
                var run = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toList();
                runs.add(run);
            }

            var nPontuations = Integer.parseInt(bf.readLine());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < nPontuations; ++i) {
                var pontuation = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toList();
                var champions = champions(runs, pontuation, input[1]);
                sb.append(String.join(" ", champions));
                sb.append("\n");
            }
            System.out.print(sb);
            input = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }

    static List<String> champions(ArrayList<List<Integer>> runs, List<Integer> pontuation, int pilots) {
        var result = new ArrayList<String>();
        var points = new ArrayList<Pilot>();

        for (int i = 0; i <= pilots; ++i) {
            points.add(new Pilot(i, 0));
        }

        for (var run : runs) {
            var classification = new ArrayList<Classification>();
            for (int i = 0; i < run.size(); ++i) {
                classification.add(new Classification(i + 1, run.get(i)));
            }
            Collections.sort(classification);

            for (int i = 0; i < pontuation.size() - 1; ++i) {
                var runnerClass = classification.get(i);
                var runner = points.get(runnerClass.player);
                runner.points += pontuation.get(i + 1);
            }
        }

        Collections.sort(points, Pilot::compareTo);
        int mostPoints = points.get(0).points;
        for (var pilot : points) {
            if (pilot.points == mostPoints) {
                result.add(pilot.id + "");
            } else {
                return result;
            }
        }
        return result;
    }
}