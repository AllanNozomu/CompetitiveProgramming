// Problem: Leetcode 54. Spiral Matrix (spiral-matrix)
// https://leetcode.com/problems/spiral-matrix

import java.util.ArrayList;
import java.util.List;

class Solution {

    record Movement(int dx, int dy, int amount){}

    public List<Integer> spiralOrder(int[][] matrix) {
        // 3 x 3  3R (0, +3) 2D(+2,0) 2L(0, -2) 1U(-1,0) 1R(0, 1) 0
        ArrayList<Integer> order = new ArrayList<>();

        int x = 0;
        int y = 0;
        order.add(matrix[x][y]);
        for (var movement : getMovement(matrix)) {
            for (int i = 0 ; i < movement.amount; ++i) {
                x += movement.dx;
                y += movement.dy;
                order.add(matrix[x][y]);
            }
        }
        return order;
    }

    public List<Movement> getMovement(int[][] matrix) {
        ArrayList<Movement> movements = new ArrayList<>();
        int rows = matrix.length;
        int columns = matrix[0].length;

        movements.add(new Movement(0, 1, columns - 1));
        rows--;
        int direction = 1; // 0 R, 1 D, 2 L, 3U
        while(rows > 0 && columns > 0) {
            switch (direction % 4) {
                case 0: // Right
                    movements.add(new Movement(0, 1, columns));
                    rows--;
                    break;
                case 1: // Down
                    movements.add(new Movement(1, 0, rows));
                    columns--;
                    break;
                case 2: // Left
                    movements.add(new Movement(0, -1, columns));
                    rows--;
                    break;
                case 3: // UP
                    movements.add(new Movement(-1, 0, rows));
                    columns--;
                    break;
            }
            direction++;
            direction %= 4;
        }
        switch (direction % 4) {
            case 0: // Right
                movements.add(new Movement(0, 1, columns));
                rows--;
                break;
            case 1: // Down
                movements.add(new Movement(1, 0, rows));
                columns--;
                break;
            case 2: // Left
                movements.add(new Movement(0, -1, columns));
                rows--;
                break;
            case 3: // UP
                movements.add(new Movement(-1, 0, rows));
                columns--;
                break;
            }
        return movements;
    }
}