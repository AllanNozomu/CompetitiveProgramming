// Problem: GeeksForGeeks: Smallest Positive Missing Number (smallest-positive-missing-number-1587115621)
// https://www.geeksforgeeks.org/problems/smallest-positive-missing-number-1587115621/1
import java.util.*;

class Solution {
    public int missingNumber(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int number = arr[i];
            if (number > 0 && number <= arr.length && arr[number - 1] != number) {
                swap(arr, number - 1, i);
            } else {
                i++;
            }
        }
        for (i = 0 ; i < arr.length; ++i) {
            if (arr[i] != i + 1) return i + 1;
        }
        return arr.length + 1;
    }

    void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
}
