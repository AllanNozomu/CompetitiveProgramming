# Problem: Leetcode 28. Find the Index of the First Occurrence in a String (find-the-index-of-the-first-occurrence-in-a-string)
# https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string
class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        if needle == "":
            return 0
        return haystack.find(needle)