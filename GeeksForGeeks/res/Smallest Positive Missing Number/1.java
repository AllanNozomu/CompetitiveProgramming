// Problem: GeeksForGeeks: Smallest Positive Missing Number (smallest-positive-missing-number-1587115621)
// https://www.geeksforgeeks.org/problems/smallest-positive-missing-number-1587115621/1
import java.util.*;

class Solution {
    public int missingNumber(int[] arr) {
        boolean[] positiveNumbers = new boolean[1000001];

        for (int number : arr) {
            if (number > 0) {
                positiveNumbers[number] = true;
            }
        }
        for (int i = 1; i < 1000001; ++i) {
            if (!positiveNumbers[i]) {
                return i;
            }
        }
        return -1;
    }
}
