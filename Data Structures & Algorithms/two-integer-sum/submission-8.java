class Solution {
    Map<Integer, Integer> map;
    public int[] twoSum(int[] nums, int target) {
        map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int targetNum = target - nums[i];
            if (map.containsKey(targetNum)) {
                return new int[] {map.get(targetNum), i};
            }
            map.put(nums[i], i);
        }
        return new int[2];
    }
}
