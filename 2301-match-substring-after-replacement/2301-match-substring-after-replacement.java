class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        // A character can always match itself without replacement
        for (int c = 0; c < 128; c++) {
            canReplace[c][c] = true;
        }

        // Record all allowed single-step replacements
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canReplace[subArr[j]][sArr[i + j]]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }

        return false;
    }
}