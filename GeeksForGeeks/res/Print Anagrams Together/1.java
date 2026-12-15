// Problem: GeeksForGeeks: Print Anagrams Together (print-anagrams-together)
// https://www.geeksforgeeks.org/problems/print-anagrams-together/1
import java.util.*;

class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        HashMap<String, ArrayList<String>> groupedAnagrams = new HashMap<>();

        for (String anagram : arr) {
            String anagramKey = convertToSortedString(anagram);
            
            if (!groupedAnagrams.containsKey(anagramKey)) {
                groupedAnagrams.put(anagramKey, new ArrayList<>());
            }
            groupedAnagrams.get(anagramKey).add(anagram);
        }

        ArrayList<ArrayList<String>> res = new ArrayList<>();
        for (var groupedAnagram : groupedAnagrams.values()) {
            res.add(groupedAnagram);
        }
        return res;
    }

    String convertToSortedString(String str) {
        int[] charCount = new int[26];

        for (char c : str.toCharArray()) {
            charCount[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0 ; i < 26; ++i) {
            for (int j = 0; j < charCount[i]; ++j) {
                sb.append((char)('a' + i));
            }
        }
        return sb.toString();
    }
}