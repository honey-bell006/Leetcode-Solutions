class Solution {
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        memo = new Boolean[n + 1][m + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        Boolean cached = memo[i][j][diff + OFFSET];
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < m && Character.isLetter(s2.charAt(j))) {
                ans = dfs(s1, s2, i, j + 1, diff - 1);
            }
        } else {
            if (i < n && Character.isLetter(s1.charAt(i))) {
                ans = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }

        memo[i][j][diff + OFFSET] = ans;
        return ans;
    }
}