// Problem: Leetcode 424. Longest Repeating Character Replacement (longest-repeating-character-replacement)
// https://leetcode.com/problems/longest-repeating-character-replacement
class Solution {

    public int characterReplacement(String s, int k) {
        int left = 1;
        int right = s.length();

        while(left < right) {
            int mid = (left + right + 1) / 2;
            if (hasMinimalCharacters(s, mid, k)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    boolean hasMinimalCharacters(String s, int length, int changes) {
        int[] charCounter = new int[26];
        
        int right = 0;
        for (; right < length; ++right) {
            int index = getCharIndex(s.charAt(right));
            charCounter[index]++;
        }
        if (getMaxCharCounter(charCounter) + changes >= length) {
            return true;
        }

        int left = 0;
        for (; right < s.length(); ++right, ++left) {
            int rIndex = getCharIndex(s.charAt(right));
            int lIndex = getCharIndex(s.charAt(left));
            charCounter[rIndex]++;
            charCounter[lIndex]--;
            if (charCounter[rIndex] + changes >= length) {
                return true;
            }
        }
        return false;
    }

    int getMaxCharCounter(int[] charCounter) {
        int max = 0;
        for (var counter : charCounter) {
            max = Math.max(max, counter);
        }
        return max;
    }

    int getCharIndex(char c) {
        return c - 'A';
    }
}