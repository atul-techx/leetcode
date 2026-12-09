class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII table for O(1) character replacement lookup
        boolean[][] canMap = new boolean[128][128];
        
        // Every character can match itself (0 replacements)
        for (int i = 0; i < 128; i++) {
            canMap[i][i] = true;
        }
        
        // Record all allowed one-step replacements
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Slide sub across every valid starting position in s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canMap[sub.charAt(j)][s.charAt(i + j)]) {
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