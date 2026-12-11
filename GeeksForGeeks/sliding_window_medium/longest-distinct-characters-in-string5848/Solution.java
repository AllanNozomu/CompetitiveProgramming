// Problem: GeeksForGeeks: Longest Distinct Characters In String (longest-distinct-characters-in-string5848)
// https://www.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1
import java.util.HashMap;

class Solution {
    public int longestUniqueSubstr(String s) {
        int longest = 0;
        int left = 0, right = 0;

        HashMap<Character,Integer> charCounter = new HashMap<Character, Integer>();
        for (char c : s.toCharArray()) {
            charCounter.put(c, 0);
        }

        while(right < s.length()) {
            if (charCounter.get(s.charAt(right)) == 0) {
                charCounter.put(s.charAt(right), 1);
                right++;
                longest = Math.max(longest, right - left);
            } else while(charCounter.get(s.charAt(right)) >= 1) {
                charCounter.put(s.charAt(left), 0);
                left++;
            }
        }

        return longest;
    }
}