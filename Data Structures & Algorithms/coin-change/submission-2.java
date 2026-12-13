class Solution {
    Map<Integer, Integer> memo;
    public int coinChange(int[] coins, int amount) {
        memo = new HashMap<>();
        return dp(coins, amount);
    }

    private int dp(int[] coins, int amount) {
        if (memo.containsKey(amount)) return memo.get(amount);
        if (amount == 0) return 0;
        if (amount < 0) {
            return -1;
        }
        int res = Integer.MAX_VALUE;

        for (int coin : coins) {
            int coinsNeeded = dp(coins, amount - coin);
            if (coinsNeeded != -1) {
                res = Math.min(res, coinsNeeded);
            }
        }
        if (res == Integer.MAX_VALUE) {
            memo.put(amount, -1);
            return memo.get(amount);
        }
        memo.put(amount, res + 1);
        return memo.get(amount);
    }
}
