// Problem: Leetcode 1706. Where Will the Ball Fall (where-will-the-ball-fall)
// https://leetcode.com/problems/where-will-the-ball-fall
class Solution {
public:
    vector<int> findBall(vector<vector<int>>& grid) {
        if (grid.size() == 0) return {};
        
        int R = grid.size();
        int C = grid[0].size();
        int changed = 0;
        
        for (int i = 0 ; i < R; ++i) {
            changed = 0;
            for (int j = 0; j < C - 1; ++j) {
                if (changed){
                    changed = 0;
                    continue;
                }
                if (grid[i][j] == 1 && grid[i][j + 1] == -1) {
                    grid[i][j] = grid[i][j + 1] = -1;
                    changed = 1;
                } else if (!changed) {
                    grid[i][j] = j + grid[i][j];
                }
            }
            if (!changed)
                grid[i][C - 1] = (C - 1) + grid[i][C - 1];
        }
        
        vector<int> result = vector<int>(C, 0);
        
        int currPos;
        for (int column = 0 ; column < C; ++column){
            currPos = column;
            for (int row = 0; row < R; ++row){
                int positionToGo = grid[row][currPos];
                
                if (positionToGo < 0 || positionToGo >= C) {
                    result[column] = -1;
                    break;
                } else {
                    currPos = positionToGo;
                }
                
            }
            if (result[column] >= 0) {
                result[column] = currPos;
            }
        }
        return result;
    }
};