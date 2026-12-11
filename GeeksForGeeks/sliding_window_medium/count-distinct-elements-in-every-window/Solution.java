// Problem: GeeksForGeeks: Count Distinct Elements In Every Window (count-distinct-elements-in-every-window)
// https://www.geeksforgeeks.org/problems/count-distinct-elements-in-every-window/1
import java.util.ArrayList;
import java.util.HashMap;

class Solution {
    ArrayList<Integer> countDistinct(int arr[], int k) {
        ArrayList<Integer> result = new ArrayList<>();

        int left = 0, right = 0;
        HashMap<Integer, Integer> windowCounter = new HashMap<>();

        for (right = 0; right < k; ++right) {
            var rightNum = arr[right];
            windowCounter.put(rightNum, windowCounter.getOrDefault(rightNum, 0) + 1);
        }
        result.add(windowCounter.size());

        while(right < arr.length) {
            var rightNum = arr[right];
            var leftNum = arr[left];

            windowCounter.put(rightNum, windowCounter.getOrDefault(rightNum, 0) + 1);
            windowCounter.put(leftNum, windowCounter.get(leftNum) - 1);
            if (windowCounter.get(leftNum) == 0){
                windowCounter.remove(leftNum);
            }
            result.add(windowCounter.size());

            right++;
            left++;
        }

        return result;
    }
}