// Problem: Leetcode 496. Next Greater Element I (next-greater-element-i)
// https://leetcode.com/problems/next-greater-element-i
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] positions = new int[10001];
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums2.length; ++i) {
            positions[nums2[i]] = i;
        }

        for (int i = 0 ; i < nums1.length; ++i) {
            int position = positions[nums1[i]];
            result[i] = -1;
            for (int j = position + 1; j < nums2.length; ++j) {
                if (nums2[j] > nums1[i]) {
                    result[i] = nums2[j];
                    break;
                }
            }
        }
        return result;
    }
}