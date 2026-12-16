// Problem: GeeksForGeeks: Maximum Of All Subarrays Of Size K (maximum-of-all-subarrays-of-size-k3101)
// https://www.geeksforgeeks.org/problems/maximum-of-all-subarrays-of-size-k3101/1
import java.util.*;

class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
        TreeMap<Integer, Integer> elements = new TreeMap<>();
        int windowSize = 0;
        ArrayList<Integer> maxNumbers = new ArrayList<>();

        for (int i = 0 ; i < arr.length; ++i) {
            int currentNumer = arr[i];
            elements.compute(currentNumer, (key, v) -> (v == null) ? 1 : v + 1);
            if (windowSize < k) {
                windowSize++;
            }

            if (windowSize == k) {
                maxNumbers.add(elements.lastKey());

                int firstNumber = arr[i - windowSize + 1];
                elements.computeIfPresent(firstNumber, (key, v) -> (v > 1) ? v - 1 : null);
            }
        }
        return maxNumbers;
    }
}