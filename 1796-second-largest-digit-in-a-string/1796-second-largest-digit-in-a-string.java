class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int d = c - '0';
                if (d > max) {
                    secondMax = max;
                    max = d;
                } else if (d < max && d > secondMax) {
                    secondMax = d;
                }
            }
        }

        return secondMax;
    }
}