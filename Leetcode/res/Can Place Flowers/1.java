// Problem: Leetcode 605. Can Place Flowers (can-place-flowers)
// https://leetcode.com/problems/can-place-flowers
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0 ; i < flowerbed.length; ++i) {
            if (canPlaceFlower(flowerbed, i)) {
                flowerbed[i] = 1;
                n--;
            }
        }
        return n <= 0;
    }

    public boolean canPlaceFlower(int[] flowerbed, int pos) {
        boolean hasPrevious = false;
        boolean hasNext = false;
        if (pos - 1 >= 0) {
            hasPrevious = flowerbed[pos - 1] == 1;
        }
        if (pos + 1 < flowerbed.length) {
            hasNext = flowerbed[pos + 1] == 1;
        }
        return !hasPrevious && !hasNext && flowerbed[pos] == 0;
    }
}