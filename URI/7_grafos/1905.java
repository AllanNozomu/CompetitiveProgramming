// Problem: URI / beecrowd 1905
// https://judge.beecrowd.com/pt/problems/view/1905
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.stream.Stream;

import javax.management.Query;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
class Main {

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));


    record Position(int x, int y) {
    }

    public static void main(String[] args) throws IOException {
        
        int cases = Integer.parseInt(bf.readLine());

        while (cases-- > 0) {
            Integer[][] maze = new Integer[5][5];

            for (int i = 0; i < 5; ++i) {
                String line = bf.readLine();
                while (line.strip().isBlank()) {
                    line = bf.readLine();
                }
                maze[i] = Stream.of(line.split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
            }

            if (canCopsWin(maze)) {
                System.out.println("COPS");
            } else {
                System.out.println("ROBBERS");
            }
        }
    }

    public static boolean canCopsWin(Integer[][] maze) {
        Queue<Position> queue = new LinkedList<Position>();
        boolean[][] visited = new boolean[5][5];
    
        queue.add(new Position(0, 0));
        visited[0][0] = true;
        while(!queue.isEmpty()) {
            var pos = queue.poll();
            if (pos.x == 4 && pos.y == 4) return true;

            enqueue(new Position(pos.x - 1, pos.y), queue, maze, visited);
            enqueue(new Position(pos.x + 1, pos.y), queue, maze, visited);
            enqueue(new Position(pos.x, pos.y - 1), queue, maze, visited);
            enqueue(new Position(pos.x, pos.y + 1), queue, maze, visited);
        }
        return false;
    }

    public static boolean isInbounds(Position pos) {
        if (pos.x < 0 || pos.y < 0 || pos.x >= 5 || pos.y >= 5) {
            return false;
        }
        return true;
    }

    public static void enqueue(Position pos, Queue<Position> queue, Integer[][] maze, boolean[][] visited) {
        if (!isInbounds(pos)) return;
        if (visited[pos.x][pos.y]) return;
        if (maze[pos.x][pos.y] == 1) return;
        queue.add(pos);
        visited[pos.x][pos.y] = true;
    }
}