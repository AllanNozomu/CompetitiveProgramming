class Solution:
    def poorPigs(self, buckets: int, minutesToDie: int, minutesToTest: int) -> int:
        T = minutesToTest // minutesToDie
        minutesToTest = 0
        
        while (T + 1 ) ** minutesToTest < buckets:
            minutesToTest += 1
            
        return minutesToTest