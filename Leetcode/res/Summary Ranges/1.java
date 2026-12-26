// Problem: Leetcode 228. Summary Ranges (summary-ranges)
// https://leetcode.com/problems/summary-ranges

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        if (nums.length == 0) return new ArrayList<>();

        ArrayList<String> response = new ArrayList<>();
        for(int i = 0; i < nums.length; ++i) {
            int first = nums[i];
            while(i + 1 < nums.length && nums[i + 1] - nums[i] == 1) i++;
            response.add(buildString(first, nums[i]));
        }
        return response;
    }

    public String buildString(int start, int end) {
        if (start == end) 
            return String.format("%d", start);
        return String.format("%d->%d", start, end);
    }
}