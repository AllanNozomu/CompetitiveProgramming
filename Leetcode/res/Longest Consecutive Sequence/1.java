// Problem: Leetcode 128. Longest Consecutive Sequence (longest-consecutive-sequence)
// https://leetcode.com/problems/longest-consecutive-sequence

import java.util.HashMap;
import java.util.HashSet;

class Solution {

    class DisjointSet {
        int[] pivots;
        int[] sizes;
        // [100,4,200,1,3,2]
        // [4, 0, 2, 3, 4, 5]
        // [3, 100, 4]
        // [100, 4, 200, 2] [1] [3]
        // 3 <- 100 <- 4
        DisjointSet (int[] nums ) {
            pivots = new int[nums.length];
            sizes = new int[nums.length];

            for (int i = 0 ; i < nums.length; ++i) {
                pivots[i] = i;
                sizes[i] = 1;
            }
        }

        int findPivot(int index) {
            int currentPivot = index;

            while(currentPivot != pivots[currentPivot]) {
                currentPivot = pivots[currentPivot];
            }

            int foundPivot = currentPivot;
            currentPivot = index;
            while(currentPivot != pivots[currentPivot]) {
                int previousPivot = currentPivot;
                currentPivot = pivots[currentPivot];
                pivots[previousPivot] = foundPivot;
            }
            return foundPivot;
        }

        boolean union(int index1, int index2) {
            int pivot1 = findPivot(index1);
            int pivot2 = findPivot(index2);

            if (pivot1 == pivot2) return false;

            int size1 = sizes[pivot1];
            int size2 = sizes[pivot2];
            if (size1 > size2) {
                pivots[pivot2] = pivot1;
                sizes[pivot1] += sizes[pivot2];
            } else {
                pivots[pivot1] = pivot2;
                sizes[pivot2] += sizes[pivot1];
            }
            return true;
        }

        int getSize(int index) {
            int pivot = findPivot(index);
            return sizes[pivot];
        }
    }

    public int longestConsecutive(int[] nums) {
            HashMap<Integer, Integer> firstNumberPosition = new HashMap<>();

            for (int i = 0; i < nums.length; ++i) {
                int num = nums[i];
                if (firstNumberPosition.containsKey(num)) continue;
                firstNumberPosition.put(num, i);
            }

            DisjointSet ds = new DisjointSet(nums);
            for (var numberPosition : firstNumberPosition.entrySet()) {
                int num = numberPosition.getKey();
                int pos = numberPosition.getValue();

                if (firstNumberPosition.containsKey(num - 1)) {
                    ds.union(pos, firstNumberPosition.get(num - 1));
                }
            }
            int max = 0;
            for (var s : ds.sizes) {
                max = Math.max(max, s);
            }
            return max;
    }
}
