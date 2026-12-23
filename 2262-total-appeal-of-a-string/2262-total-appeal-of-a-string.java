import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            totalAppeal += (long) (i - lastPos[c]) * (n - i);
            lastPos[c] = i;
        }

        return totalAppeal;
    }
}