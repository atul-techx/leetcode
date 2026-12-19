class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            if (i + word.length() > n) {
                return false;
            }
            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(i + j) != word.charAt(j)) {
                    return false;
                }
            }
            i += word.length();
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}