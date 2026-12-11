// Problem: Leetcode 290. Word Pattern (word-pattern)
// https://leetcode.com/problems/word-pattern
class Solution {
    public boolean wordPattern(String pattern, String s) {
        final char[] patternChars = pattern.toCharArray();

        final List<String> words = Arrays.asList(s.split(" "));

        if (patternChars.length != words.size()) {
            return false;
        }

        final Map<Character, String> mapCharToString = new HashMap<>();
        final Map<String, Character> mapStringToChar = new HashMap<>();

        for (int i = 0; i < patternChars.length; ++i) {
            final Character currentChar = patternChars[i];
            final String currentWord = words.get(i);


            if (mapCharToString.containsKey(currentChar)) {
                if (!mapCharToString.get(currentChar).equals(currentWord)) {
                    return false;
                }
            } else {
                mapCharToString.put(currentChar, currentWord);
            }

            if (mapStringToChar.containsKey(currentWord)) {
                if (!mapStringToChar.get(currentWord).equals(currentChar)) {
                    return false;
                }
            } else {
                mapStringToChar.put(currentWord, currentChar);
            }
            mapCharToString.put(currentChar, currentWord);
            mapStringToChar.put(currentWord, currentChar);
        }
        return true;
    }
}