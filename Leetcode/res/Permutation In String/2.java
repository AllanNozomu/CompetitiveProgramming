// Problem: Leetcode 567. Permutation In String (permutation-in-string)
// https://leetcode.com/problems/permutation-in-string

import java.util.HashMap;
import java.util.HashSet;

class Solution {
    class CharCounter {
        int counter;
        int original;

        public CharCounter(int counter, int original) {
            this.counter = counter;
            this.original = original;
        }
    }

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        HashMap<Character, CharCounter> counter = new HashMap<>();

        for (char c : s1.toCharArray()) {
            counter.compute(c, (key, cc) -> {
                if (cc == null) {
                    return new CharCounter(1, 1);
                }
                cc.counter++;
                cc.original++;
                return cc;
            });
        }
        HashSet<Character> usedCharacters = new HashSet<>();
        for (int right = 0; right < s2.length(); ++right) {
            if (right >= s1.length()) {
                char cLeft = s2.charAt(right - s1.length());
                counter.computeIfPresent(cLeft, (key, cc) -> {
                    cc.counter++;
                    if (cc.counter > 0) {
                        usedCharacters.remove(key);
                    }
                    return cc;
                });
            }

            char cRight = s2.charAt(right);
            counter.computeIfPresent(cRight, (key, cc) -> {
                cc.counter--;
                if (cc.counter <= 0) {
                    usedCharacters.add(key);
                }
                return cc;
            });
            if (usedCharacters.size() == counter.size()) return true;
        }

        return false;
    }
}