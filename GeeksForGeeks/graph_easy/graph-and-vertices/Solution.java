// Problem: GeeksForGeeks: Graph And Vertices (graph-and-vertices)
// https://www.geeksforgeeks.org/problems/graph-and-vertices/1
class Solution {
    static long count(int n) {
        return Math.round(Math.pow(2, sumUpTo(n)));
    }

    static int sumUpTo(int n) {
        if (n == 1) return 0;
        return sumUpTo(n - 1) + n - 1;
    }
}
