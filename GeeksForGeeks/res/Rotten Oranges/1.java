// Problem: GeeksForGeeks: Rotten Oranges (rotten-oranges2536)
// https://www.geeksforgeeks.org/problems/rotten-oranges2536/1
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    record Position(int x, int y, int time){}

    public int orangesRot(int[][] mat) {
       
        Queue<Position> rotOranges = new LinkedList<Position>();
        boolean[][] visited = new boolean[mat.length][mat[0].length];
        
        for (int i = 0; i < mat.length; ++i) {
            for (int j = 0; j < mat[i].length; ++j) {
                if (mat[i][j] == 2) {
                    rotOranges.add(new Position(i, j, 0));
                    visited[i][j] = true;
                }
            }
        }
        int maxTime = 0;
        int[][] deltas = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while(!rotOranges.isEmpty()) {
            var current = rotOranges.poll();
            maxTime = Math.max(maxTime, current.time);

            for (var delta : deltas) {
                var newPos = new Position(current.x + delta[0], current.y + delta[1], current.time + 1);
                if (isInbounds(newPos, mat)) {
                    if (mat[newPos.x][newPos.y] == 1) {
                        mat[newPos.x][newPos.y] = 2;
                        visited[newPos.x][newPos.y] = true;
                        rotOranges.add(newPos);
                    }
                }
            }
        }
        for (int i = 0; i < mat.length; ++i) {
            for (int j = 0; j < mat[i].length; ++j) {
                if (mat[i][j] == 1) {
                    return -1;
                }
            }
        }
        return maxTime;
    }

    public boolean isInbounds(Position p, int[][] mat) {
        return p.x >= 0 && p.y >= 0 && p.x < mat.length && p.y < mat[0].length;
    }
    
}