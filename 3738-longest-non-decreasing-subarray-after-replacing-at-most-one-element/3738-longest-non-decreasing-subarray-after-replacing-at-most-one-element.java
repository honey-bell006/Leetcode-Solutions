
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            ans = Math.max(ans, Math.max(l + 1, r + 1));

            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return Math.min(ans, n);
    }
}
