class Solution {
    public String longestPalindrome(String s) {
        int maxSize = 1;
        int indexMax = 0;

        for (int i = 0; i < s.length(); i++) {
            int currSize = 1;
            int left = i;
            int right = i;
            while (left - 1 >= 0 && right + 1 < s.length() && s.charAt(left - 1) == s.charAt(right + 1)) {
                currSize += 2;
                left--;
                right++;
                if (currSize > maxSize) {
                    maxSize = currSize;
                    indexMax = left;
                }
            }
            currSize = 2;
            left = i;
            right = i + 1;
            if (currSize > maxSize && right < s.length() && s.charAt(left) == s.charAt(right)) {
                    maxSize = currSize;
                    indexMax = left;
                }
            
            while (left - 1 >= 0 && right + 1 < s.length() && s.charAt(left - 1) == s.charAt(right + 1) && s.charAt(left) == s.charAt(right)) {
                currSize += 2;
                left--;
                right++;
                if (currSize > maxSize) {
                    maxSize = currSize;
                    indexMax = left;
                }
            }
        }

        return s.substring(indexMax, indexMax + maxSize);
    }
}
