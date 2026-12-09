class Solution {
    public int maxProfit(int[] prices) {
        int currStock = -1;
        int ans = 0;
        for (int i = 0; i < prices.length; i++) {
            if (currStock >= 0 && prices[i] > currStock) {
                ans += (prices[i] - currStock);
                currStock = -1;
            }
            if (currStock == -1 && i + 1 < prices.length && prices[i + 1] > prices[i]) {
                currStock = prices[i];
            }
        }
        return ans;
    }
}