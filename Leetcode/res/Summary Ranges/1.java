// Problem: Leetcode 228. Summary Ranges (summary-ranges)
// https://leetcode.com/problems/summary-ranges

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        if (nums.length == 0) return new ArrayList<>();

        int previous = nums[0];
        int first = nums[0];
        boolean isFirst = true;
        ArrayList<String> result = new ArrayList<>();

        for (var num : nums) {
            System.out.println(String.format("First %d Previous %d Now %d", first, previous, num));
            if (!isFirst) {
                if (Math.abs((long)num - (long)previous) > 1) {
                    result.add(buildString(first, previous));
                    first = num;
                }
            }
            isFirst = false;
            previous = num;
        }
        result.add(buildString(first, previous));
        return result;
    }

    public String buildString(int start, int end) {
        if (start == end) return String.format("%d", start);
        return String.format("%d->%d", start, end);
    }
}