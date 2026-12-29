// Problem: Leetcode 210. Course Schedule II (course-schedule-ii)
// https://leetcode.com/problems/course-schedule-ii

import java.util.ArrayDeque;
import java.util.HashSet;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] order = new int[numCourses];
        int orderIndex = 0;
        
        HashSet<Integer>[] blockedBy = new HashSet[numCourses];
        HashSet<Integer>[] unlocks = new HashSet[numCourses];
        boolean[] taken = new boolean[numCourses];
        for (int i = 0; i < numCourses; ++i) {
            blockedBy[i] = new HashSet<>();
            unlocks[i] = new HashSet<>();
        }

        for (var prerequisite : prerequisites) {
            blockedBy[prerequisite[0]].add(prerequisite[1]);
            unlocks[prerequisite[1]].add(prerequisite[0]);
        }

        ArrayDeque<Integer> disciplines = new ArrayDeque<>();
        for (int i = 0; i < numCourses; ++i) {
            if (blockedBy[i].isEmpty()) {
                disciplines.add(i);
                taken[i] = true;
            }
        }

        while(!disciplines.isEmpty()) {
            int currentDiscilpine = disciplines.poll();

            order[orderIndex] = currentDiscilpine;
            orderIndex++;

            for (int blockedDiscipline : unlocks[currentDiscilpine]) {
                blockedBy[blockedDiscipline].remove(currentDiscilpine);
                if (blockedBy[blockedDiscipline].isEmpty() && !taken[blockedDiscipline]) {
                    disciplines.offer(blockedDiscipline);
                    taken[blockedDiscipline] = true;
                }
            }
        }
        if (orderIndex < numCourses) {
            return new int[0];
        }

        return order;
    }
}