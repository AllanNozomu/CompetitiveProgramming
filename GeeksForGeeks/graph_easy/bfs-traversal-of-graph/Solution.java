// Problem: GeeksForGeeks: Bfs Traversal Of Graph (bfs-traversal-of-graph)
// https://www.geeksforgeeks.org/problems/bfs-traversal-of-graph/1
import java.util.*;

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        var order = new ArrayList<Integer>();
        boolean[] visited = new boolean[adj.size()];

        Queue<Integer> q = new LinkedList<Integer>();
        q.add(0);
        visited[0] = true;
        while(!q.isEmpty()) {
            var current = q.poll();
            order.add(current);
            for (var neighbour : adj.get(current)) {
                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }
        
        return order;
    }
}