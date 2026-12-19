class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for (String word : words) {
            if (!s.startsWith(word, idx)) {
                return false;
            }
            idx += word.length();
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}