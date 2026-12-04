class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        // Iterate from the start; the first match found is guaranteed to be the smallest index
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        
        // No matching pair found
        return -1;
    }
}