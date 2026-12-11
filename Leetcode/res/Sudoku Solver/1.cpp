// Problem: Leetcode 37. Sudoku Solver (sudoku-solver)
// https://leetcode.com/problems/sudoku-solver
class Solution {
public:
    void solveSudoku(vector<vector<char>>& board) {
        solveSudokuAux(board, 0, 0);
    }
    
    bool solveSudokuAux(vector<vector<char>>& board, int r, int c) {
        if (r == 9) return true;
        if (board[r][c] == '.') {
            for (int i = 1; i <= 9; ++i) {
                board[r][c] = '0' + i;
                if (checkRow(board, r) && checkCol(board, c) && checkGrid(board, r, c)) {
                    if (solveSudokuAux(board, (c == 8) ? r + 1 : r, (c + 1) % 9)) return true;
                }   
            }
            board[r][c] = '.';
            return false;
        }
        
        return solveSudokuAux(board, (c == 8) ? r + 1 : r, (c + 1) % 9);
    }
    
    bool checkRow(vector<vector<char>> & board, int row) {
        int visited[10] = {0};
        for (char c : board[row]) {
            if (c == '.') continue;
            if (visited[c - '1']) return false;
            visited[c - '1'] = 1;
        }
        return true;
    }
    
    bool checkCol(vector<vector<char>> & board, int col) {
        int visited[10] = {0};
        for (vector<char>& row : board) {
            if (row[col] == '.') continue;
            if (visited[row[col] - '1']) return false;
            visited[row[col] - '1'] = 1;
        }
        return true;
    }
    
    bool checkGrid(vector<vector<char>>& board, int row, int col) {
        row = (row / 3) * 3;
        col = (col / 3) * 3;
        int visited[10] = {0};
        
        
        for (int r = row; r < row + 3; ++r) {
            for (int c = col; c < col + 3; ++c) {
                if (board[r][c] == '.') continue;
                if (visited[board[r][c] - '1']) return false;
                visited[board[r][c] - '1'] = 1;
            }
        }
        return true;
    }
};