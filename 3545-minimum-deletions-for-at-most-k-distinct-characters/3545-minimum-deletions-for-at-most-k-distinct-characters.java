import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int deletions = 0;
        int toRemove = distinct - k;

        for (int f : freq) {
            if (f > 0) {
                deletions += f;
                toRemove--;
                if (toRemove == 0) {
                    break;
                }
            }
        }

        return deletions;
    }
}