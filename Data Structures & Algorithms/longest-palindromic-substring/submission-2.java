class Solution {
    public String longestPalindrome(String s) {
        int ans = 0;
        int startIndexOfMax = 0;

        for (int i = 0; i < s.length(); i++) {
            // For odd
            int left = i;
            int right = i;
            int currLength = 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (currLength > ans) {
                    ans = currLength;
                    startIndexOfMax = left;
                }
                left--; right++;
                currLength += 2;
            }

            // For even
            left = i;
            right = i + 1;
            currLength = 2;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (currLength > ans) {
                    ans = currLength;
                    startIndexOfMax = left;
                }
                left--; right++;
                currLength += 2;
            }
        }
        
        return s.substring(startIndexOfMax, startIndexOfMax + ans);
    }
}
