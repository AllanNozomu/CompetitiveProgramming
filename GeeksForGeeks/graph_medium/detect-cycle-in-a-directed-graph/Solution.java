// Problem: GeeksForGeeks: Detect Cycle In A Directed Graph (detect-cycle-in-a-directed-graph)
// https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        HashMap<Integer, HashSet<Integer>> children = new HashMap<>();
        HashMap<Integer, HashSet<Integer>> parents = new HashMap<>();

        for (int i = 0; i < adj.size(); ++i) {
            children.put(i, new HashSet<>());
            parents.put(i, new HashSet<>());
        }

        for (int i = 0; i < adj.size(); ++i) {
            for (int index : adj.get(i)) {
                children.get(i).add(index);
                parents.get(index).add(i);
            }
        }

        Queue<Integer> toRemove = new LinkedList<>();
        for (int i = 0; i < children.size(); ++i) {
            if (children.get(i).isEmpty()) {
                toRemove.add(i);
            }
        }
        int removed = 0;
        while(!toRemove.isEmpty()) {
            int removing = toRemove.poll();
            removed++;

            for (var parent : parents.get(removing)) {
                var childrenFromParents = children.get(parent);
                childrenFromParents.remove(removing);
                if (childrenFromParents.isEmpty()) {
                    toRemove.add(parent);
                }
            }
        }
        return removed != adj.size();
    }
}