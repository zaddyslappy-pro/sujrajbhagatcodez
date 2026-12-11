class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Quick edge case: if s is longer than t, it can never be a subsequence
        if (n > m) {
            return false;
        }
        // Any single-character string can match any non-empty t by replacing s[0] with t[0]
        if (n == 1) {
            return true;
        }

        // pref[i] = earliest index in t needed to match s[0..i] (-1 if impossible)
        int[] pref = new int[n];
        int j = 0; // pointer in t
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++; // move past matched character for the next character of s
            } else {
                pref[i] = -1;
            }
        }

        // If the entire string s already matches without any replacement
        if (pref[n - 1] != -1) {
            return true;
        }

        // suff[i] = latest index in t from which s[i..n-1] can be matched (-1 if impossible)
        int[] suff = new int[n];
        j = m - 1; // pointer in t from the right
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--; // move left past matched character
            } else {
                suff[i] = -1;
            }
        }

        // Case 1: Replace s[0] -> need s[1..n-1] to match starting at index >= 1 in t
        if (suff[1] > 0) {
            return true;
        }

        // Case 2: Replace s[n - 1] -> need s[0..n-2] to match ending at index <= m - 2 in t
        if (pref[n - 2] != -1 && pref[n - 2] < m - 1) {
            return true;
        }

        // Case 3: Replace an interior character s[i] (0 < i < n - 1)
        // We need at least 1 character in t strictly between pref[i - 1] and suff[i + 1]
        for (int i = 1; i < n - 1; i++) {
            if (pref[i - 1] != -1 && suff[i + 1] != -1 && pref[i - 1] + 1 < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }
}