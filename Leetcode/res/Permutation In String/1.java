// Problem: Leetcode 567. Permutation In String (permutation-in-string)
// https://leetcode.com/problems/permutation-in-string

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int[] charCounter = new int[26];
        for (char c : s1.toCharArray()) {
            charCounter[c - 'a']++;
        }

        for (int i = 0 ; i <= s2.length() - s1.length(); ++i) {
            if (charCounter[s2.charAt(i) - 'a'] > 0) {
                if (checkInclusion(i, s1.length(), s2, charCounter)) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean checkInclusion(int index, int length, String s2, int[] charCounter) {
        int[] currentCharCounter = new int[26];
        for (int i = index; i < index + length; ++i) {
            currentCharCounter[s2.charAt(i) - 'a']++;
        }
        for (int i = 0; i < charCounter.length; ++i) {
            if (currentCharCounter[i] != charCounter[i]) {
                return false;
            }
        }
        return true;
    }
}