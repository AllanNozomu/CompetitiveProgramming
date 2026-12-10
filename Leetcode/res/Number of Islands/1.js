/**
 * @param {character[][]} grid
 * @return {number}
 */

var dfs = function(i, j, grid, visited) {
    if (i < 0 || j < 0) return;
    if (i >= grid.length || j >= grid[i].length) return;
    if (visited[i][j]) return;

    visited[i][j] = true;
    if (grid[i][j] == '1') {
        dfs(i + 1, j, grid, visited);
        dfs(i - 1, j, grid, visited);
        dfs(i, j + 1, grid, visited);
        dfs(i, j - 1, grid, visited);
    }
}

var numIslands = function(grid) {
    let visited = [];
    for (let i = 0; i < grid.length; i++) {
        visited.push(new Array(grid[i].length));
        for (let j = 0; j < grid[i].length; j++) {
            visited[i][j] = false;
        }
    }
    let numberOfIslands = 0;
    for (let i = 0; i < grid.length; i++) {
        for (let j = 0; j < grid[i].length; j++) {
            if (!visited[i][j] && grid[i][j] == '1') numberOfIslands++;
            dfs(i, j, grid, visited);
        }
    }

    return numberOfIslands;
};