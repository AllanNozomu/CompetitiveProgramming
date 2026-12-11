// Problem: URI / beecrowd 1121
// https://judge.beecrowd.com/pt/problems/view/1121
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

    static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

    static class Robot {
        int x;
        int y;
        int direction;
        int points;

        Robot(int x, int y, char directionChar) {
            this.x = x;
            this.y = y;
            switch (directionChar) {
                case 'N' : direction = 0; break;
                case 'L' : direction = 1; break;
                case 'S' : direction = 2; break;
                case 'O' : direction = 3; break;
            }

            this.points = 0;
        }

        void turnLeft() {
            direction--;
            if (direction < 0) {
                direction = deltas.length - 1;
            }
        }

        void turnRight() {
            direction++;
            if (direction >= deltas.length) {
                direction = 0;
            }
        }

        void foward(char[][] maze) {
            int newX = x + deltas[direction][0]; 
            int newY = y + deltas[direction][1];
            if (newX < 0 || newY < 0 || newX >= maze.length || newY >= maze[0].length) return;

            switch (maze[newX][newY]) {
                case '#': return;
                case '*': {
                    maze[newX][newY] = '.';
                    points++;
                }
            }
            x = newX;
            y = newY;
        }

        public String toString() {
            return String.format("(%d, %d) %d %d", x, y, direction, points);
        }
    }

    static int deltas[][] = { // Right increasse
        {-1, 0},
        {0, 1},
        {1, 0},
        {0, -1},
    };
 
    public static void main(String[] args) throws IOException {
        
        var dimensions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);

        while(!(dimensions[0] == 0 && dimensions[1] == 0 && dimensions[2] == 0)) {

            char maze[][] = new char[dimensions[0]][dimensions[1]];
            Robot robot = null;
            for (int i = 0 ; i < maze.length; ++i) {
                var line = bf.readLine();
                for (int j = 0 ; j < maze[0].length; ++j){
                    maze[i][j] = line.charAt(j);
                    if (isRobot(maze[i][j])) {
                        robot = new Robot(i, j, maze[i][j]);
                    }
                }
            }
            var instructions = bf.readLine();
            for (char c : instructions.toCharArray()) {
                if (c == 'F') {
                    robot.foward(maze);
                } else if (c == 'D'){
                    robot.turnRight();
                } else if (c == 'E'){
                    robot.turnLeft();
                }
            }
            System.out.println(robot.points);

            dimensions = Stream.of(bf.readLine().split(" ")).map(Integer::parseInt).toArray(Integer[]::new);
        }
    }

    static boolean isRobot(char tile) {
            switch (tile) {
            case 'N' :
            case 'L' :
            case 'S' :
            case 'O' : return true;
        }
        return false;
    }
}