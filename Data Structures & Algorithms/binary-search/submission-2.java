class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        int index = BS(nums,low,high,target);
        return index;        
    }
    static int BS(int[] nums, int low, int high, int target){
        if(low>high || low > nums.length || high < 0){
            return -1;
        }
        int mid = low + (high-low)/2;
        if(nums[mid] == target){
            return mid;
        }
        if(nums[mid] > target){
            high = mid-1;
            return BS(nums,low,high,target);
        }
        if(nums[mid] < target){
            low = mid+1;
            return BS(nums,low,high,target);
        }
        return -1;
    }
}
