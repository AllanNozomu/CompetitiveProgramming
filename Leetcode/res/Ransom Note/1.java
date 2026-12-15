// Problem: Leetcode 383. Ransom Note (ransom-note)
// https://leetcode.com/problems/ransom-note
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] charCounter = new int[26];
        
        for (char c : magazine.toCharArray()) {
            charCounter[c - 'a']++;
        }
        for (char c : ransomNote.toCharArray()) {
            if (charCounter[c - 'a'] == 0) {
                return false;
            }
            charCounter[c - 'a']--;
        }
        return true;
    }


}