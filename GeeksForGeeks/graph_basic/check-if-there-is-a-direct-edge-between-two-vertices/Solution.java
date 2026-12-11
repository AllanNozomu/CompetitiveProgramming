// Problem: GeeksForGeeks: Check If There Is A Direct Edge Between Two Vertices (check-if-there-is-a-direct-edge-between-two-vertices)
// https://www.geeksforgeeks.org/problems/check-if-there-is-a-direct-edge-between-two-vertices/1
import java.util.ArrayList;

class Solution {
    public boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        return adj.get(u).contains(v) || adj.get(v).contains(u);
        
    }
}