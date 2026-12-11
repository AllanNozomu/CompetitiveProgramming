// Problem: GeeksForGeeks: Shortest Path From 1 To N (shortest-path-from-1-to-n)
// https://www.geeksforgeeks.org/problems/shortest-path-from-1-to-n/1


class Solution {
    record Position(int vertice, int distance){}

    public int minimumStep(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 0;
        dp[2] = 1;
        for (int i = 3; i <= n; ++i) {
            if (i % 3 == 0) {
                dp[i] = Math.min(dp[i / 3] + 1, dp[i - 1] + 1);
            } else {
                dp[i] = dp[i - 1] + 1;
            }
        }
        return dp[n];
    }
}
