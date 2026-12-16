class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int noRep = 1;       // Longest non-decreasing subarray ending at i - 1 with 0 replacements
        int prevNoRep = 0;   // Longest non-decreasing subarray ending at i - 2 with 0 replacements
        int repBefore = 1;   // Longest valid subarray ending at i - 1 with replacement before i - 1
        int ans = 1;

        for (int i = 1; i < n; i++) {
            // Option 1: Replace nums[i] itself to extend the unreplaced run ending at i - 1
            int repAtCurr = noRep + 1;

            // Option 2: Replacement occurred at some index k < i (nums[i] stays unchanged)
            int newRepBefore = 2; // Start fresh by replacing nums[i - 1] with nums[i]
            if (nums[i] >= nums[i - 1]) {
                newRepBefore = Math.max(newRepBefore, repBefore + 1);
            }
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                newRepBefore = Math.max(newRepBefore, prevNoRep + 2);
            }

            // Option 3: No replacement at all
            int newNoRep = (nums[i] >= nums[i - 1]) ? noRep + 1 : 1;

            ans = Math.max(ans, Math.max(repAtCurr, Math.max(newRepBefore, newNoRep)));

            prevNoRep = noRep;
            noRep = newNoRep;
            repBefore = newRepBefore;
        }

        return ans;
    }
}