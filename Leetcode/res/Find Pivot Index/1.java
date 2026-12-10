class Solution {
    public int pivotIndex(int[] nums) {
        int pivot = 0;
        int leftSum = 0;
        int rightSum = 0;
        for (int i = 1; i < nums.length; ++i) {
            rightSum += nums[i];
        }


        while(leftSum != rightSum && pivot < nums.length - 1) {
            leftSum += nums[pivot];
            pivot++;
            rightSum -= nums[pivot];
        }
        if (leftSum == rightSum) {
            return pivot;
        }

        return -1;
    }
}