class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];
        int ans = 1;

        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            if (i + 1 < n && nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, suff[i]);
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, pref[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, suff[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return ans;
    }
}