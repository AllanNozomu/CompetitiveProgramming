// Problem: GeeksForGeeks: Print Adjacency List (print-adjacency-list)
// https://www.geeksforgeeks.org/problems/print-adjacency-list/1
import java.util.ArrayList;

class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int V, int edges[][]) {
        var graph = new ArrayList<ArrayList<Integer>>();

        for (int i = 0; i < V; ++i) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0 ; i < edges.length; ++i) {
            int s = edges[i][0];
            int e = edges[i][1];
            graph.get(s).add(e);
            graph.get(e).add(s);
        }
        return graph;
    }
}