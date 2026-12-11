class Solution {
    public int maxArea(int[] heights) {
        int ans = 0;
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            ans = Math.max(ans, area(heights, left, right));
            if (heights[left] < heights[right]) left++;
            else right--;
        }
        
        return ans;
    }

    private int area(int[] heights, int left, int right) {
        int length = right - left;
        int maxHeight = Math.min(heights[left], heights[right]);
        return length * maxHeight;
    }
}
