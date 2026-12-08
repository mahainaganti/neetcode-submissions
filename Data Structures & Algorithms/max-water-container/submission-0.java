class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int max = 0;
        while(left < right) {
            if(height[left] < height[right]) {
                int area = (right - left) * height[left];
                if(area > max) {
                    max = area;
                }
                left++;
            }else {
                int area = (right - left)* height[right];
                if(area > max) {
                    max = area;
                }
                right--;
            }
        }
        return max;
    }
}