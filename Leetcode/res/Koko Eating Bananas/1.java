// Problem: Leetcode 875. Koko Eating Bananas (koko-eating-bananas)
// https://leetcode.com/problems/koko-eating-bananas
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int left = 1;
        int right = 0;
        for (int bananas : piles) {
            right = Math.max(right, bananas);
        }

        while(left < right) {
            int mid = (left + right) / 2;
            if (canEatBananas(mid, piles, h)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public boolean canEatBananas(int rate, int[] piles, int h) {
        int currentHours = 0;
        for (int bananas : piles) {
            currentHours += (bananas / rate);
            if (bananas % rate != 0) currentHours++;
        }
        return currentHours <= h;
    }
}