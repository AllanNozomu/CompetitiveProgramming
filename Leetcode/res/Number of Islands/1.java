// Problem: Leetcode 200. Number of Islands (number-of-islands)
// https://leetcode.com/problems/number-of-islands
class Solution {
    public int numIslands(char[][] grid) {
        int counter = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for (int i  = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    counter++;
                    visitDFS(grid, i, j, visited);
                }
            }
        }
        return counter;
    }

    public void visitDFS(char[][] grid, int x, int y, boolean[][] visited) {
        final var maxX = grid.length;
        final var maxY = grid[0].length;

        if (!inBounds(x, y, maxX, maxY)) {
            return;
        }
        if (visited[x][y]) {
            return;
        }
        if (grid[x][y] != '1') {
            return;
        }

        visited[x][y] = true;

        final var neighbours = getNeighbours(x, y);
        for (final var neighbour : neighbours) {
            visitDFS(grid, neighbour[0], neighbour[1], visited);
        }
    }

    public boolean inBounds(int x, int y, int maxX, int maxY) {
        return x >= 0 && y >= 0
          && x < maxX && y < maxY;
    }

    public List<int[]> getNeighbours(int x, int y) {
        List<int[]> directions = new ArrayList<int[]>();
        directions.add(new int[] {0, 1});
        directions.add(new int[] {1, 0});
        directions.add(new int[] {0, -1});
        directions.add(new int[] {-1, 0});
        
        return directions
            .stream()
            .map(pair -> new int[] {pair[0] + x, pair[1] + y })
            .collect(Collectors.toList());
    } 
}