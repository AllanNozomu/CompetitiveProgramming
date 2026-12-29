// Problem: Leetcode 2101. Detonate The Maximum Bombs (detonate-the-maximum-bombs)
// https://leetcode.com/problems/detonate-the-maximum-bombs

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

class Solution {
    public int maximumDetonation(int[][] bombs) {
        int maxBombs = 0;
        HashMap<Integer, ArrayList<Integer>> reachableBombs = new HashMap<>();
        HashMap<Integer, HashSet<Integer>> memo = new HashMap<>();

        for (int i = 0 ; i < bombs.length; ++i) {
            reachableBombs.put(i, new ArrayList<>());
            for (int j = 0; j < bombs.length; ++j) {
                if (i == j) continue;

                if (canExplode(i, j, bombs)) {
                    reachableBombs.get(i).add(j);
                }
            }
        }

        for (int i = 0; i < bombs.length; ++i) {
            var explodedBombs = detonate(i, reachableBombs, memo);
            maxBombs = Math.max(maxBombs, explodedBombs.size());
        }

        return maxBombs;
    }

    public HashSet<Integer> detonate(int bombIndex, HashMap<Integer, ArrayList<Integer>> reachableBombs, HashMap<Integer, HashSet<Integer>> memo) {
        HashSet<Integer> explodedBombs = new HashSet<>();
        ArrayDeque<Integer> toExplode = new  ArrayDeque<>();
        toExplode.offer(bombIndex);
        explodedBombs.add(bombIndex);

        while(!toExplode.isEmpty()) {
            int explodingBomb = toExplode.poll();

            for (var newExplosion : reachableBombs.get(explodingBomb)) {
                if (explodedBombs.contains(newExplosion)) 
                    continue; 
                explodedBombs.add(newExplosion);

                if (memo.containsKey(newExplosion)) {
                    explodedBombs.addAll(memo.get(newExplosion));
                } else {
                    toExplode.add(newExplosion);
                }
            }
        }
        memo.put(bombIndex, explodedBombs);
        return explodedBombs;
    }

    public boolean canExplode(int explodingIndex, int targetIndex, int[][] bombs) {
        var explodingBomb = bombs[explodingIndex];
        var targetBomb = bombs[targetIndex];

        double dx = (double)explodingBomb[0] - (double)targetBomb[0];
        double dy = (double)explodingBomb[1] - (double)targetBomb[1];
        double distance = Math.sqrt(dx * dx + dy * dy);

        return (distance <= explodingBomb[2]);
    }
}