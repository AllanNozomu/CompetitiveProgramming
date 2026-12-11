# Problem: Leetcode 10. Regular Expression Matching (regular-expression-matching)
# https://leetcode.com/problems/regular-expression-matching
class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        program = re.compile('^{}$'.format(p))
        if program.match(s):
            return True
        return False