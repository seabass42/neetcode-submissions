class Solution {
    public int countSubstrings(String s) {
        int numPalindromes = 0;

        for (int i = 0; i < s.length(); i++) {
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                numPalindromes++;
                left--;
                right++;
            }

            left = i;
            right = i + 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                numPalindromes++;
                right++;
                left--;
            }
        }

        return numPalindromes;
    }
}
