class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int distance = heights.length-1;
        int max = 0;
        
        while (left < right) {
            if (heights[left] < heights[right]) {
                max = Math.max(max, (heights[left] * distance));
                left++;
            } else {
                max = Math.max(max, (heights[right] * distance));
                right--;
            }
            distance--;
        }
        return max;
    }
}
