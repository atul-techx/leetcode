class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t where s[0..i] finishes matching
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (j < m && t.charAt(j) != c) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = m;
            }
        }
        
        // Already a subsequence with 0 replacements
        if (pref[n - 1] < m) {
            return true;
        }
        
        // suff[i] = latest index in t where s[i..n-1] starts matching
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (j >= 0 && t.charAt(j) != c) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }
        
        // Try replacing s[i] for each i in [0, n - 1]
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            
            if (left + 1 < right) {
                return true;
            }
        }
        
        return false;
    }
}