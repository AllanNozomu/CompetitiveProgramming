# Problem: Leetcode 458. Poor Pigs (poor-pigs)
# https://leetcode.com/problems/poor-pigs
class Solution:
    def poorPigs(self, buckets: int, minutesToDie: int, minutesToTest: int) -> int:
        T = minutesToTest // minutesToDie
        minutesToTest = 0
        
        while (T + 1 ) ** minutesToTest < buckets:
            minutesToTest += 1
            
        return minutesToTest