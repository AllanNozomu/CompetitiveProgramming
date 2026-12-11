// Problem: Leetcode 939. Minimum Area Rectangle (minimum-area-rectangle)
// https://leetcode.com/problems/minimum-area-rectangle
class Solution {
public:
    int area(pair<int, int>& diagonal1, pair<int, int>& diagonal2) {
        return abs((diagonal1.first - diagonal2.first) * (diagonal1.second - diagonal2.second));
    }
    
    int minAreaRect(vector<vector<int>>& points) {
        unordered_map<int, unordered_map<int, bool>> pointsMap;
        
        for (auto& point : points) {
            pointsMap[point[0]][point[1]] = true;
        }
        
        int smallest = 0;
        
        for (auto& pList1 : points) {
            for (auto& pList2 : points) {
                pair<int, int> p1 = {pList1[0], pList1[1]};
                pair<int, int> p2 = {pList2[0], pList2[1]};
                
                if (p1.first == p2.first || p1.second == p2.second) continue;
                
                if (pointsMap[p1.first][p2.second] && pointsMap[p2.first][p1.second]) {
                    int currArea = area(p1, p2);
                    if (smallest == 0 || currArea < smallest)
                        smallest = currArea;
                }
            }
        }
        return smallest;
    }
};
