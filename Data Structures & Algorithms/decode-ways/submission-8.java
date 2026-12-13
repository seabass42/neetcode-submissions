class Solution {
    Map<Integer, Integer> memo;
    public int numDecodings(String s) {
        memo = new HashMap<>();
        memo.put(s.length(), 1);
        return dp(s, 0);
    }

    private int dp(String s, int i) {
        if (memo.containsKey(i)) return memo.get(i);
        if (s.charAt(i) == '0') {
            return 0;
        }

        int numToAdd = dp(s, i + 1);

        if (i + 1 < s.length() && (s.charAt(i) == '1' || s.charAt(i) == '2' && s.charAt(i + 1) < '7')) {
            numToAdd += dp(s, i + 2);
        }
        memo.put(i, numToAdd);
        return memo.get(i);
    }
}
