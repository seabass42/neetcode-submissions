class Solution {
    Map<Integer, Integer> memo;
    public int lengthOfLIS(int[] nums) {
        int ans = -1000;
        memo = new HashMap<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            ans = Math.max(ans, dp(nums, i));
        }

        return ans;
    }

    private int dp(int[] nums, int i) {
        if (i == 0) return 1;
        if (memo.containsKey(i)) return memo.get(i);

        int max = 1;
        int curr = 1;
        for (int j = i - 1; j >= 0; j--) {
            if (nums[i] > nums[j]) {
                max = Math.max(max, max + dp(nums, j));
                curr = Math.max(max, curr);
            }
            max = 1;
        }

        memo.put(i, curr);
        return memo.get(i);

    }
}

// Start with for loop in main method going from nums.length - 1 to 0
// For every iteration, calculate the length of greatest increasing subsequence ending at i
// 
