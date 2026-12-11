// Problem: Leetcode 557. Reverse Words in a String III (reverse-words-in-a-string-iii)
// https://leetcode.com/problems/reverse-words-in-a-string-iii
class Solution {
	public String reverseWords(String sentence) {
        final var words = sentence.split(" ");
        final var formattedWords = new String[words.length];

        for (int i = 0 ; i < words.length; ++i) {
            formattedWords[i] = reverseWord(words[i]);
        }
        return String.join(" ", formattedWords);
    }

    public static String reverseWord(String word) {
        var result = "";
        for (int i = 0; i < word.length(); ++i) {
            result = String.format("%c%s", word.charAt(i), result);
        }
        return result;
    }
}