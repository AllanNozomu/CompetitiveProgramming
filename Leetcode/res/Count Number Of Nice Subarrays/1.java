// Problem: Leetcode 1248. Count Number Of Nice Subarrays (count-number-of-nice-subarrays)
// https://leetcode.com/problems/count-number-of-nice-subarrays

import java.util.ArrayDeque;

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int count = 0;

        ArrayDeque<Integer> oddsPositions = new ArrayDeque<>();

        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] % 2 == 1) {
                oddsPositions.offer(i);
            }
        }
        
        ArrayDeque<Integer> currentWindow = new ArrayDeque<>();
        int lastOddPosition = 0;
        while(!oddsPositions.isEmpty()) {
            int currentOddPosition = oddsPositions.poll();
            currentWindow.offer(currentOddPosition);

            if (currentWindow.size() == k) {
                
                int evenNumbersLeft = currentWindow.peekFirst() - lastOddPosition + 1;
                int evenNumbersRight;
                if (oddsPositions.isEmpty()) {
                    evenNumbersRight = nums.length - currentWindow.peekLast();
                } else {
                    evenNumbersRight = oddsPositions.peek() - currentWindow.peekLast();
                    // System.out.println(String.format("%d %d",  oddsPositions.peek(), currentWindow.peekLast()));
                }
                // System.out.println(String.format("%d %d = %d", evenNumbersLeft, evenNumbersRight, evenNumbersLeft * evenNumbersRight));
                count += evenNumbersLeft * evenNumbersRight;
                lastOddPosition = currentWindow.poll() + 1;
            }
        }

        return count;
    }
}