// Problem: Leetcode 997. Find The Town Judge (find-the-town-judge)
// https://leetcode.com/problems/find-the-town-judge
class Solution {
    public int findJudge(int n, int[][] trust) {
        int townJudge = -1;
        int[] numberOfTrusts = new int[n];
        boolean[] trustAnyone = new boolean[n];
        for (var relation : trust) {
            if (relation[0] == relation[1]) continue;
            trustAnyone[relation[0] - 1] = true;
            numberOfTrusts[relation[1] - 1]++;
        }
        for (int i = 0; i < n; ++i) {
            if (!trustAnyone[i] && numberOfTrusts[i] == n - 1) {
                if (townJudge != -1) {
                    return -1;
                } else {
                    townJudge = i + 1;
                }
            }
        }
        
        return townJudge;
    }
}