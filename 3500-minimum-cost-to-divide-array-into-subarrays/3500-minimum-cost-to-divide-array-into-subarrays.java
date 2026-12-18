class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNum = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNum[i + 1] = prefixNum[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];
        long kTotalCost = (long) k * totalCost;

        long[] dp = new long[n + 1];
        int[] dq = new int[n + 1];
        int head = 0;
        int tail = 0;

        // Initial line j = 0: slope = -prefixCost[0] = 0, intercept = dp[0] = 0
        dq[tail++] = 0;

        for (int i = 1; i <= n; i++) {
            long x = prefixNum[i] + k;

            // Advance head while the next line is at least as good at x
            while (head + 1 < tail && eval(dq[head + 1], x, prefixCost, dp) <= eval(dq[head], x, prefixCost, dp)) {
                head++;
            }

            int best = dq[head];
            dp[i] = prefixNum[i] * prefixCost[i] + kTotalCost + eval(best, x, prefixCost, dp);

            // Maintain lower convex hull by removing redundant lines from the back
            if (i < n) {
                while (tail - head >= 2 && isRedundant(dq[tail - 2], dq[tail - 1], i, prefixCost, dp)) {
                    tail--;
                }
                dq[tail++] = i;
            }
        }

        return dp[n];
    }

    private long eval(int j, long x, long[] prefixCost, long[] dp) {
        return -prefixCost[j] * x + dp[j];
    }

    private boolean isRedundant(int l1, int l2, int l3, long[] c, long[] dp) {
        return (dp[l2] - dp[l1]) * (c[l3] - c[l2]) >= (dp[l3] - dp[l2]) * (c[l2] - c[l1]);
    }
}