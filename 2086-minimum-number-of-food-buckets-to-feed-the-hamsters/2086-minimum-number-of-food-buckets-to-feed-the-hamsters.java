class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Bucket at i + 1 feeds hamster at i and any hamster at i + 2
                    i += 3;
                    continue;
                }
                if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                    i++;
                    continue;
                }
                return -1;
            }
            i++;
        }

        return buckets;
    }
}