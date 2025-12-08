class Solution:
    def climbStairs(self, n: int) -> int:
        # Bottom-up DP: each step can be reached from one or two steps behind
        if n <= 2:
            return n
        one_back, two_back = 2, 1  # ways to reach i-1 and i-2
        for _ in range(3, n + 1):
            one_back, two_back = one_back + two_back, one_back
        return one_back
