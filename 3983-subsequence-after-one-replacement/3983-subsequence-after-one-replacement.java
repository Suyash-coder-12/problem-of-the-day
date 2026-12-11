class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // prefix[i] = earliest index in t where s[0 ... i - 1] finishes matching
        int[] prefix = new int[n];
        int lastMatched = -1;
        int tIdx = 0;

        for (int i = 0; i < n; i++) {
            prefix[i] = lastMatched;
            if (lastMatched == m) {
                continue;
            }
            char target = s.charAt(i);
            while (tIdx < m && t.charAt(tIdx) != target) {
                tIdx++;
            }
            if (tIdx < m) {
                lastMatched = tIdx;
                tIdx++;
            } else {
                lastMatched = m; // Cannot match s[0 ... i]
            }
        }

        // Backward pass: track latest index in t where s[i + 1 ... n - 1] starts matching
        int nextMatched = m;
        int rIdx = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            // Check if at least one character in t exists strictly between prefix[i] and nextMatched
            if (prefix[i] + 1 < nextMatched) {
                return true;
            }

            char target = s.charAt(i);
            while (rIdx >= 0 && t.charAt(rIdx) != target) {
                rIdx--;
            }
            if (rIdx >= 0) {
                nextMatched = rIdx;
                rIdx--;
            } else {
                // Suffix s[i ... n - 1] cannot be matched, so no smaller i can succeed
                break;
            }
        }

        return false;
    }
}