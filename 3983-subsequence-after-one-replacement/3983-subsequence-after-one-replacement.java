class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        if (isSubsequence(s, t)) {
            return true;
        }

        int[] earliest = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            earliest[i] = (p < m) ? p : m;
            if (p < m) {
                p++;
            }
        }

        int[] latest = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            latest[i] = q;
            if (q >= 0) {
                q--;
            }
        }

        for (int i = 0; i < n; i++) {
            int prevEnd = (i > 0) ? earliest[i - 1] : -1;
            int nextStart = (i + 1 < n) ? latest[i + 1] : m;
            if (prevEnd < m && nextStart >= 0 && prevEnd + 1 < nextStart) {
                return true;
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}