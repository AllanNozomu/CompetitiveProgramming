# Problem: Leetcode 593. Valid Square (valid-square)
# https://leetcode.com/problems/valid-square
class Solution:

    def dist(a,b):
        return ((a[0] - b[0]) * (a[0] - b[0]) + (a[1] - b[1]) * (a[1] - b[1]))
    
    def validSquare(self, p1: List[int], p2: List[int], p3: List[int], p4: List[int]) -> bool:
        p = sorted([p1, p2, p3, p4])
        
        return dist(p[0], p[1]) != 0 and dist(p[0], p[1]) == dist(p[1], p[3]) and dist(p[1], p[3]) == dist(p[3], p[2]) and dist(p[3], p[2]) == dist(p[2], p[0]) and dist(p[0],p[3])==dist(p[1],p[2])