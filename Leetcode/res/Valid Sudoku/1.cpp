// Problem: Leetcode 36. Valid Sudoku (valid-sudoku)
// https://leetcode.com/problems/valid-sudoku
class Solution {
public:
    bool isValidSudoku(vector<vector<char>>& board) {
        for (vector<char>& row : board) {
            if (!checkRow(row)) return false;
        }
        for (int i = 0; i < board.size(); ++i) {
            if (!checkColumn(board, i)) return false;
        }
        
        
        for (int rowI = 0; rowI < 3; ++rowI) {
            for (int colI = 0; colI < 3; ++colI) {
                if (!checkBox(board, rowI, colI)) return false;
            }
        }
        return true;
    }
    
    bool checkRow(vector<char>& row) {
        int seenNumbers[9] = {0};
        
        for (char cell : row) {
            if (cell == '.') continue;
            if (seenNumbers[cell - '1']) {
                return false;
            }
            seenNumbers[cell - '1'] = 1;
        }
        return true;
    }
    
    bool checkColumn(vector<vector<char>>& board, int colIndex) {
        int seenNumbers[9] = {0};
        
        for (vector<char>& row : board) {
            char cell = row[colIndex];
            if (cell == '.') continue;
            if (seenNumbers[cell - '1']) {
                return false;
            }
            seenNumbers[cell - '1'] = 1;
        }
        return true;
    }
    
    bool checkBox(vector<vector<char>>& board, int boxRow, int boxCol){
        int seenNumbers[9] = {0};
        
        for (int i = boxRow * 3; i < (boxRow + 1) * 3; ++i) {
            for (int j = boxCol * 3; j < (boxCol + 1) * 3; ++j) {
                char cell = board[i][j];
                if (cell == '.') continue;
                if (seenNumbers[cell - '1']) {
                    return false;
                }
                seenNumbers[cell - '1'] = 1;
            }
        }
        return true;
    }
};