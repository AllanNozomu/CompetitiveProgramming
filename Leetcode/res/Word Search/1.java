// Problem: Leetcode 79. Word Search (word-search)
// https://leetcode.com/problems/word-search
class Solution {
    public boolean exist(char[][] board, String word) {
        int height = board.length;
        int width = board[0].length;

        boolean[][] visited = newVisitedArray(width, height);

        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                
                if (dfs(board, word, 0, x, y, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean[][] newVisitedArray(int width, int height) {
        boolean[][] visited = new boolean[height][width];

        for (int y  = 0 ; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                visited[y][x] = false;
            }
        }
        return visited;
    }

    public boolean inBounds(int x, int y, int width, int height) {
        return x >=0 
            && y >= 0 
            && x < width 
            && y < height;
    }

    public List<int[]> getNeighbours(int x, int y) {
        int[][] directions = new int[][] {
            new int[] { 0, 1 },
            new int[] { 1, 0 },
            new int[] { 0, -1 },
            new int[] { -1, 0 },
        };
        List<int[]> neighbours = new ArrayList<int[]>();

        for (final var direction : directions) {
             neighbours.add(new int[] { x + direction[0], y + direction[1] });
        }
        return neighbours;
    }

    public boolean dfs(char[][] board, String word, int index, int x, int y, boolean[][] visited) {
        int height = board.length;
        int width = board[0].length;

        if (index == word.length()) {
            return true;
        }

        if (!inBounds(x, y, width, height)) {
            return false;
        }

        if (visited[y][x]) {
            return false;
        }
        if (board[y][x] != word.charAt(index)) {
            return false;
        }

        visited[y][x] = true;
        for (final var neighbour : getNeighbours(x, y)) {
            if (dfs(board, word, index + 1, neighbour[0], neighbour[1], visited)) {
                return true;
            }
        }
        visited[y][x] = false;
        return false;
    }
}