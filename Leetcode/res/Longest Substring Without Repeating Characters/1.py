# Problem: Leetcode 3. Longest Substring Without Repeating Characters (longest-substring-without-repeating-characters)
# https://leetcode.com/problems/longest-substring-without-repeating-characters
class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        alphabet = {}
        i = 0 
        lslen = 0
        lsstr = ''
        previous = 0
        
        for i in range(len(s)):
            if s[i] in alphabet and alphabet[s[i]] >= previous:
                if i - previous > lslen:
                    lslen = i - previous
                previous = alphabet[s[i]] + 1
            alphabet[s[i]] = i
        if len(s) - previous > lslen:
            lslen = len(s) - previous
        return lslen