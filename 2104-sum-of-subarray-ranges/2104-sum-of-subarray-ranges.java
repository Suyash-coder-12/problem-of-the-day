class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        long total = 0;

        // Pass 1: Add contribution of each element as subarray maximum
        int top = 0;
        for (int i = 0; i <= n; i++) {
            while (top > 0 && (i == n || nums[stack[top - 1]] <= nums[i])) {
                int mid = stack[--top];
                int left = (top == 0) ? -1 : stack[top - 1];
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) {
                stack[top++] = i;
            }
        }

        // Pass 2: Subtract contribution of each element as subarray minimum
        top = 0;
        for (int i = 0; i <= n; i++) {
            while (top > 0 && (i == n || nums[stack[top - 1]] >= nums[i])) {
                int mid = stack[--top];
                int left = (top == 0) ? -1 : stack[top - 1];
                total -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) {
                stack[top++] = i;
            }
        }

        return total;
    }
}