class Solution {
public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {
        if (edges.empty()) {
            sort(score.begin(), score.end());
            int ans = 0;
            for (int i = 0; i < n; ++i) {
                ans += score[i] * (i + 1);
            }
            return ans;
        }

        vector<int> prereq(n, 0);
        for (const auto& e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int full = (1 << n) - 1;
        vector<int> dp(1 << n, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; ++mask) {
            int cur = dp[mask];
            if (cur < 0) continue;
            int step = __builtin_popcount(static_cast<unsigned int>(mask)) + 1;
            int rem = full ^ mask;
            while (rem) {
                int i = __builtin_ctz(static_cast<unsigned int>(rem));
                rem &= rem - 1;
                if ((prereq[i] & mask) == prereq[i]) {
                    int next_mask = mask | (1 << i);
                    int cand = cur + score[i] * step;
                    if (cand > dp[next_mask]) {
                        dp[next_mask] = cand;
                    }
                }
            }
        }

        return dp[full];
    }
};