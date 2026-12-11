// Problem: URI / beecrowd 1100
// https://judge.beecrowd.com/pt/problems/view/1100
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Stream;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

    record Position (int x, int y) {

        public boolean equalsPosition(Position pos) {
            return x == pos.x && y == pos.y;
        }
    }

    public static void main(String[] args) throws IOException {
        String input;
        StringBuilder sb = new StringBuilder();
        while((input = bf.readLine()) != null) {
            var positionStr = input.split(" ");
            var positions = Stream.of(positionStr).map(Main::convertStringToPosition).toArray(Position[]::new);

            var hops = minHops(positions[0], positions[1]);
            sb.append(String.format("To get from %s to %s takes %d knight moves.\n", positionStr[0], positionStr[1], hops));
        }
        System.out.print(sb);
    }

    public static int minHops(Position start, Position end) {
        int[][] visited = new int[8][8];

        if (start.equalsPosition(end)) {
            return 0;
        }

        Queue<Position> q = new LinkedList<Position>();
        q.add(start);
        visited[start.x][start.y] = 1;

        while(!q.isEmpty()) {
            var curr = q.poll();
            var currLevel = visited[curr.x][curr.y];
            if (curr.equalsPosition(end)) {
                return currLevel -1;
            }

            for (Position neigh : getNeighbours(curr)) {
                if (visited[neigh.x][neigh.y] == 0) {
                    visited[neigh.x][neigh.y] = currLevel + 1;
                    q.add(neigh);
                }
            }
        }
        return -1;
    } 

    public static Position convertStringToPosition(String posString) {
        return new Position((int)(posString.charAt(0) - 'a'), Integer.parseInt(posString.substring(1)) - 1);
    }

    public static List<Position> getNeighbours(Position position) {
        int[][] deltas = {
            {1,2},
            {1,-2},
            {-1,2},
            {-1, -2},
            {2,1},
            {2,-1},
            {-2,1},
            {-2,-1}
        };
        return Stream.of(deltas).map(delta -> 
            new Position(position.x + delta[0], position.y + delta[1])
        )
        .filter(Main::isInbounds)
        .toList();
    }

    public static boolean isInbounds(Position position) {
        return position.x >= 0 && position.y >= 0 && position.x < 8 && position.y < 8;
    }
}