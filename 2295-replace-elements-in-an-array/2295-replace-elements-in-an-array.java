import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> valToIndex = new HashMap<>(n * 2);

        for (int i = 0; i < n; i++) {
            valToIndex.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valToIndex.remove(oldVal);
            nums[idx] = newVal;
            valToIndex.put(newVal, idx);
        }

        return nums;
    }
}