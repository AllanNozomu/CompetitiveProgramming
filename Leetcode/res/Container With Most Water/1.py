# Problem: Leetcode 11. Container With Most Water (container-with-most-water)
# https://leetcode.com/problems/container-with-most-water
class Solution:
    def maxArea(self, height: List[int]) -> int:
        ini = 0
        end = len(height) - 1
        biggest = 0
        while(ini <= end):
            biggest = max(biggest, min(height[ini], height[end]) * (end - ini))
            if (height[ini] < height[end]):
                ini += 1
            else:
                end -= 1
        return biggest
        