# Problem: Leetcode 832. Flipping an Image (flipping-an-image)
# https://leetcode.com/problems/flipping-an-image
class Solution:
    def flipAndInvertImage(self, A: List[List[int]]) -> List[List[int]]:
        return [
            [0 if c == 1 else 1 for c in r[::-1]] for r in A
        ]