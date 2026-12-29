// Problem: Leetcode 1030. Matrix Cells In Distance Order (matrix-cells-in-distance-order)
// https://leetcode.com/problems/matrix-cells-in-distance-order

import java.util.ArrayDeque;

class Solution {

    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        int[][] result = new int[rows * cols][2];
        boolean[][] visited = new boolean[rows][cols];
        int index = 0;

        ArrayDeque<int[]> queue = new ArrayDeque<>();
        
        queue.offer(new int[] {rCenter, cCenter});
        visited[rCenter][cCenter] = true;

        while(!queue.isEmpty()) {
            var currentPosition = queue.poll();

            result[index][0] = currentPosition[0];
            result[index][1] = currentPosition[1];
            index++;

            enqueuePositionIfValid(rows, cols, new int[] {currentPosition[0] - 1, currentPosition[1]}, visited, queue);
            enqueuePositionIfValid(rows, cols, new int[] {currentPosition[0] + 1, currentPosition[1]}, visited, queue);
            enqueuePositionIfValid(rows, cols, new int[] {currentPosition[0], currentPosition[1] - 1}, visited, queue);
            enqueuePositionIfValid(rows, cols, new int[] {currentPosition[0], currentPosition[1] + 1}, visited, queue);
        }

        return result;
    }

    void enqueuePositionIfValid(int rows, int cols, int[] position, boolean[][] visited, ArrayDeque<int[]> queue) {
        if (!isInbounds(rows, cols, position)) return;
        if (visited[position[0]][position[1]]) return;

        visited[position[0]][position[1]] = true;
        queue.offer(position);
    }

    boolean isInbounds(int rows, int cols, int[] position) {
        return (position[0] >= 0 && position[0] < rows && position[1] >= 0 && position[1] < cols);
    }
}