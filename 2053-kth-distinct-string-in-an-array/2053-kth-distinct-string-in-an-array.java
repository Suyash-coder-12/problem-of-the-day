import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Boolean> isDistinct = new HashMap<>((arr.length * 4) / 3 + 1);

        for (String s : arr) {
            isDistinct.put(s, !isDistinct.containsKey(s));
        }

        for (String s : arr) {
            if (isDistinct.get(s) && --k == 0) {
                return s;
            }
        }

        return "";
    }
}