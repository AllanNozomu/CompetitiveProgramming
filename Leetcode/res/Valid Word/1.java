// Problem: Leetcode 3136. Valid Word (valid-word)
// https://leetcode.com/problems/valid-word
class Solution {
    public boolean isValid(String word) {
        boolean containsVowel = false;
        boolean containsConsonant = false;

        if (word.length() < 3) {
            return false;
        }

        for (int i = 0; i < word.length(); ++i) {
            final char c = word.charAt(i);

            if (isDigit(c)) {
                continue;
            }
            if (isVowel(c)) {
                containsVowel = true;
                continue;
            }
            if (isConsonant(c)) {
                containsConsonant = true;
                continue;
            }
            return false;
        }
        return containsVowel && containsConsonant;
    }

    public boolean isDigit(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        return false;
    }

    public boolean isLetter(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        return false;
    }

    public boolean isVowel(char c) {
        if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') return true;
        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
    }

    public boolean isConsonant(char c) {
        return isLetter(c) && !isVowel(c);
    }
}