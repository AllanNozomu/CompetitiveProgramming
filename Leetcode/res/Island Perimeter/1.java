// Problem: Leetcode 463. Island Perimeter (island-perimeter)
// https://leetcode.com/problems/island-perimeter



class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == 1) {
                    perimeter += countWater(makePair(i, j), grid);
                }
            }
        }
        return perimeter;
    }

    boolean isWater(int[] position, int[][] grid) {
        var r = position[0];
        var c = position[1];
        if (!isInbounds(position, grid)) return true;

        return grid[r][c] == 0;
    }

    boolean isInbounds(int[] position, int[][] grid) {
        var r = position[0];
        var c = position[1];
        return !(r < 0 || c < 0 || r >= grid.length || c >= grid[0].length);
    }

    int countWater(int[] position, int[][] grid) {
        int perimeter = 0;
        var r = position[0];
        var c = position[1];
        if (isWater(makePair(r + 1, c), grid)) {
            perimeter++;
        }
        if (isWater(makePair(r - 1, c), grid)) {
            perimeter++;
        }
        if (isWater(makePair(r, c + 1), grid)) {
            perimeter++;
        }
        if (isWater(makePair(r, c - 1), grid)) {
            perimeter++;
        }
        return perimeter;
    }

    int[] makePair(int a, int b) {
        return new int[] {a,b};
    }
}