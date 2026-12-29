import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            int[] sorted = score.clone();
            Arrays.sort(sorted);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += (i + 1) * sorted[i];
            }
            return total;
        }

        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int base = dp[mask];
            if (base == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;
            for (int rem = fullMask ^ mask; rem != 0; rem &= rem - 1) {
                int bit = rem & -rem;
                int i = Integer.numberOfTrailingZeros(bit);
                if ((mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | bit;
                    int candidate = base + pos * score[i];
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}