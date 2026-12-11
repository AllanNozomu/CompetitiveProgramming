# Problem: Leetcode 557. Reverse Words in a String III (reverse-words-in-a-string-iii)
# https://leetcode.com/problems/reverse-words-in-a-string-iii
class Solution:
    def reverseWord(self, s : str) -> str:
        return s[::-1]

    def reverseWords(self, s: str) -> str:
        words = s.split(" ")
        words = [self.reverseWord(word) for word in words]
        return " ".join(words)
            
        