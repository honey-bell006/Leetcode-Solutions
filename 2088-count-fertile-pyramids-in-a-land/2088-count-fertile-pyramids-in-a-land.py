class Solution:
    def countPyramids(self, grid: list[list[int]]) -> int:
        def count_upward(g: list[list[int]]) -> int:
            m, n = len(g), len(g[0])
            dp = [row[:] for row in g]
            total = 0

            for i in range(m - 2, -1, -1):
                for j in range(n):
                    if dp[i][j] == 1:
                        left = dp[i + 1][j - 1] if j - 1 >= 0 else 0
                        mid = dp[i + 1][j]
                        right = dp[i + 1][j + 1] if j + 1 < n else 0
                        dp[i][j] = 1 + min(left, mid, right)
                        total += dp[i][j] - 1

            return total

        return count_upward(grid) + count_upward(grid[::-1])

