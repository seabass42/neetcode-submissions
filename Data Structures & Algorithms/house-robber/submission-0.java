class Solution {
    Map<Integer, Integer> memo;
    public int rob(int[] nums) {
        memo = new HashMap<>();
        return dp(nums, nums.length - 1);
    }

    private int dp(int[] nums, int i) {
        if (i == 0) return nums[0];
        if (i == 1) return Math.max(nums[0], nums[1]);
        if (memo.containsKey(i)) return memo.get(i);

        memo.put(i, Math.max(dp(nums, i - 2) + nums[i], dp(nums, i - 1)));
        return memo.get(i);
    }
}
