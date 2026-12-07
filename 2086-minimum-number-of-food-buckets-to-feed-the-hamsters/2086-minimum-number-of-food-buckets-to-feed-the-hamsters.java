class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prefer placing a bucket to the right so it can also feed hamsters[i + 2]
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i + 1 (bucket) and i + 2 (now already fed)
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}