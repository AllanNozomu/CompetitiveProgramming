// Problem: GeeksForGeeks: Smallest Window in a String Containing All the Characters of Another String (smallest-window-in-a-string-containing-all-the-characters-of-another-string)
// https://www.geeksforgeeks.org/problems/smallest-window-in-a-string-containing-all-the-characters-of-another-string/1

class Solution {
    public static String minWindow(String s, String p) {
        int[] charCounter = new int[26];
        int[] pCharCounter = new int[26];

        for (char c : p.toCharArray()) {
            charCounter[c - 'a']++;
            pCharCounter[c - 'a']++;
        }

        int left = s.length();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (charCounter[c - 'a'] > 0) {
                left = Math.min(left, i);
            }
        }
        
        int bestIndex = -1;
        int smallestSize = s.length();
        for(int right = left; right < s.length(); ++right) {
            var currentcharIndex = s.charAt(right) - 'a';
            if (pCharCounter[currentcharIndex] > 0) {
                charCounter[currentcharIndex]--;
            }

            while(usedAllChars(charCounter)) {
                if (smallestSize > right - left) {
                    smallestSize = right - left;
                    bestIndex = left;
                }
                var leftCharIndex = s.charAt(left) - 'a';
                if (pCharCounter[leftCharIndex] > 0) {
                    charCounter[leftCharIndex] = Math.min(charCounter[leftCharIndex] + 1, pCharCounter[leftCharIndex]);
                }
                left++;
            }
        }

        if (bestIndex == -1) {
            return "";
        }
        return s.substring(bestIndex, bestIndex + smallestSize + 1);
    }

    static boolean usedAllChars(int[] charCounter) {
        for (int counter : charCounter) {
            if (counter > 0) {
                return false;
            }
        }
        return true;
    }
}