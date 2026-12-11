class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int pivot = left;
        System.out.println("Pivot: " + pivot);

        int leftSearch = binarySearch(nums, target, 0, pivot);
        if (leftSearch != -1) return leftSearch;

        return binarySearch(nums, target, pivot, nums.length - 1);
    }

    int binarySearch(int[] nums, int target, int left, int right) {

        while (left <= right) {
            int mid = (right + left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }
}
