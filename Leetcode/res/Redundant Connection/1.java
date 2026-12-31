// Problem: Leetcode 684. Redundant Connection (redundant-connection)
// https://leetcode.com/problems/redundant-connection
class Solution {
    class DisjointSet {
        int[] parents;

        DisjointSet(int size) {
            parents = new int[size];
            for (int i = 0 ; i < size; ++i) {
                parents[i] = i;
            }
        }

        int find(int x) {
            int parent = x;
            while(parents[parent] != parent) {
                parent = parents[parent];
            }
            pathCompression(x, parent);
            
            return parent;
        }

        void pathCompression(int x, int newParent) {
            int parent = x;
            while(parents[parent] != parent) {
                int temp = parents[parent];
                parents[parent] = newParent;
                parent = temp;
            }
        }

        boolean union(int x, int y) {
            int parentX = find(x);
            int parentY = find(y);

            if (sameSet(parentX, parentY)) return false;

            parents[parentX] = parentY;
            return true;
        }

        boolean sameSet(int x, int y) {
            int parentX = find(x);
            int parentY = find(y);

            return parentX == parentY;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        DisjointSet ds = new DisjointSet(edges.length + 1);
        for (var edge : edges) {
            if (!ds.union(edge[0], edge[1])) {
                return edge;
            }
        }
        return new int[0];
    }
}