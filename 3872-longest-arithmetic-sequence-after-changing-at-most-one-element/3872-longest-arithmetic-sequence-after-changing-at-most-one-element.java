class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // left[i]: longest unchanged arithmetic subarray ending at i
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: longest unchanged arithmetic subarray starting at i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 3; // Since n >= 4, changing one element always yields length >= 3

        for (int i = 0; i < n; i++) {
            // Option 1: Replace nums[i] to extend the run to its left or right
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Option 2: Replace nums[i] to bridge left and right runs
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if ((diff & 1) == 0) {
                    int d = diff / 2;
                    int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}