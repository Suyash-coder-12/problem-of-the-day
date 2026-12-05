class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (top > 0) {
                int diff = Math.abs(stack[top - 1] - c);
                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }
            stack[top++] = c;
        }

        return new String(stack, 0, top);
    }
}