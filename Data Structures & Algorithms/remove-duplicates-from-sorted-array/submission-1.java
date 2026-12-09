class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length < 2) return nums.length;
        Set<Integer> set = new HashSet<>();
        int index = 0;
        set.add(nums[index]);
        for (int i = 1; i < nums.length; i++) {
            if (nums[index] == nums[i]) {
                continue;
            }
            set.add(nums[i]);
            index++;
            nums[index] = nums[i];
        }

        return set.size();
    }
}