import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        if (k >= 26) {
            return 0;
        }

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}