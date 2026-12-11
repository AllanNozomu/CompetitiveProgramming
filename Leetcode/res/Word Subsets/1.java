// Problem: Leetcode 916. Word Subsets (word-subsets)
// https://leetcode.com/problems/word-subsets
class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {

        final List<String> result = new ArrayList<>();
        final int[] charCounter = reduceStrings(words2);

        for (final var word : words1) {
            if (isSubset(charCounter, word)) {
                result.add(word);
            }
        }
        return result;
    }

    public int[] reduceStrings(String[] words) {
        int[] allWordCharCounter = new int[26];
        for (int i = 0 ; i < 26; ++i) {
            allWordCharCounter[i] = 0;
        }

        for (final var word : words) {
            int[] currentWordCharCounter = new int[26];
            for (int i = 0 ; i < 26; ++i) {
                currentWordCharCounter[i] = 0;
            }

            for (final var charWord : word.toCharArray()) {
                currentWordCharCounter[charWord - 'a']++;
            }

            for (char i = 0; i < 26; ++i) {
                allWordCharCounter[i] = Math.max(allWordCharCounter[i], currentWordCharCounter[i]);
            }
        }
        return allWordCharCounter;
    }

    public String charTimes(char c, int times) {
        String result = "";
        for (int i = 0; i < times; ++i) {
            result += c;
        }
        return result;
    }

    public boolean isSubset(int[] charCounter, String b) {
        int[] charsCounterInB = new int[26];
        for (int i = 0 ; i < 26; ++i) {
            charsCounterInB[i] = 0;
        }
        for (final char charB : b.toCharArray()) {
            charsCounterInB[charB - 'a']++;
        }

        for (int i = 0 ; i < 26; ++i) {
            if (charCounter[i] > charsCounterInB[i]) {
                return false;
            }
        }
        return true;
    }
}