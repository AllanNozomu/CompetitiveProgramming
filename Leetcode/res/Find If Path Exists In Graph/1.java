// Problem: Leetcode 1971. Find If Path Exists In Graph (find-if-path-exists-in-graph)
// https://leetcode.com/problems/find-if-path-exists-in-graph

import java.util.HashSet;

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

        void union(int x, int y) {
            int parentX = find(x);
            int parentY = find(y);

            parents[parentX] = parentY;
        }

        boolean sameSet(int x, int y) {
            int parentX = find(x);
            int parentY = find(y);

            return parentX == parentY;
        }
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        DisjointSet ds = new DisjointSet(n);

        for (var edge : edges) {
            ds.union(edge[0], edge[1]);
        }
        return ds.sameSet(source, destination);
    }
}