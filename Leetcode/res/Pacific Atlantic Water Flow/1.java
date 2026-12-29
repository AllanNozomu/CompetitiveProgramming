// Problem: Leetcode 417. Pacific Atlantic Water Flow (pacific-atlantic-water-flow)
// https://leetcode.com/problems/pacific-atlantic-water-flow

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();

        boolean[][] pacificVisited = new boolean[heights.length][heights[0].length];
        boolean[][] atlanticVisited = new boolean[heights.length][heights[0].length];
        
        for (int i = 0; i < heights.length; ++i) {
            canReachOcean(heights, i, 0, pacificVisited);
            canReachOcean(heights, i, heights[0].length - 1, atlanticVisited);
        }
        for (int i = 0; i < heights[0].length; ++i) {
            canReachOcean(heights, 0, i, pacificVisited);
            canReachOcean(heights, heights.length - 1, i, atlanticVisited);
        }

        for (int i = 0; i < heights.length; ++i) {
            for (int j = 0; j < heights[0].length; ++j) {
                if (pacificVisited[i][j] && atlanticVisited[i][j]) {
                    List<Integer> position = new ArrayList<>();
                    position.add(i);
                    position.add(j);
                    result.add(position);
                }
            }
        }

        return result;
    }


    void canReachOcean(int[][] heights, int r, int c, boolean[][] visited) {
        visited[r][c] = true;
        int currentHeight = heights[r][c];

        int[] dx = {0, 1, 0, -1};
        int[] dy = {-1, 0, 1, 0};
        for (int i = 0; i < dx.length; ++i) {
            int newR = r + dx[i];
            int newC = c + dy[i];
            
            if (isPotionReachable(heights, newR, newC, visited, currentHeight)) {
                canReachOcean(heights, newR, newC, visited);
            }
        }
    }



    boolean isPotionReachable(int[][] heights, int r, int c, boolean[][] visited, int previousHeight) {
        if (r < 0 || c < 0 || r >= heights.length || c >= heights[0].length) return false;
        if (visited[r][c]) return false;

        return heights[r][c] >= previousHeight;
    }
}