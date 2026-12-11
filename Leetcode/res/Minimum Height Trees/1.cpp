// Problem: Leetcode 310. Minimum Height Trees (minimum-height-trees)
// https://leetcode.com/problems/minimum-height-trees
class Solution {
public:
    pair<vector<int>, int> bfs(int start, unordered_map<int,vector<int>>& graph) {
        queue<pair<int, int>> q;
        unordered_map<int, int> visited;
        visited[start] = 1;
        
        q.push({start, 1});
        vector<int> res;
        int maxValue = 0;
        
        while(!q.empty()) {
            pair<int, int> curr = q.front();
            q.pop();
            
            if (curr.second > maxValue) {
                maxValue = curr.second;
                res = vector<int>{curr.first};
            } else {
                res.push_back(curr.first);
            }
            
            for (int neighbor : graph[curr.first]) {
                if (!visited[neighbor]){
                    visited[neighbor] = 1;
                    q.push({neighbor, curr.second+1});
                }
            }
        }
        return {res, maxValue};
    }
    
    vector<int> dfs(int curr, int end, unordered_map<int,vector<int>>& graph, unordered_map<int, int>& visited)     {
        for (int neighbor : graph[curr]) {
            if (!visited[neighbor]) {
                visited[neighbor] = 1;
                if (neighbor == end) {
                    return vector<int>{end};
                }
                vector<int> res = dfs(neighbor, end, graph, visited);
                if (res.size() > 0) {
                    res.push_back(neighbor);
                    return res;
                }
            }
        }
        return vector<int>();
    }
    
    vector<int> findMinHeightTrees(int n, vector<vector<int>>& edges) {
        if (edges.empty()) return vector<int>{0};
        
        unordered_map<int,vector<int>> graph;
        unordered_map<int,int> visited;
        
        for (vector<int>& edge : edges) {
            graph[edge[0]].push_back(edge[1]);
            graph[edge[1]].push_back(edge[0]);
        }
        
        pair<vector<int>, int> first_border = bfs(edges[0][0], graph);
        pair<vector<int>, int> second_border = bfs(first_border.first[0], graph);
        
        visited[first_border.first[0]] = 1;
        vector<int> path = dfs(first_border.first[0], second_border.first[0], graph, visited);
        path.push_back(first_border.first[0]);
        
        for (int p : path) {
            cout << p << endl;
        }

        vector<int> res;
        res.push_back(path[second_border.second / 2]);
        if (second_border.second % 2 == 0) {
            res.push_back(path[second_border.second / 2 - 1]);
        }
        return res;
    }
};