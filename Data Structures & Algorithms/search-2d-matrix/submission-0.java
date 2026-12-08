class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix.length-1;
        int findex = floor(matrix,low,high,target);
        if(findex == -2){
            return true;
        }
        if(findex == -1){
            return false;
        }
        if(findex>=0){
            int start = 0;
            int end = matrix[findex].length-1;
            boolean res = BS(matrix[findex], start, end, target);
            return res;
        }
        return false;
    }
    static int floor(int[][] matrix, int low, int high, int target){
        if(low > high){
            return high;
        }
        int mid = low + (high-low)/2;
        if(matrix[mid][0] == target){
            return -2;
        }
        if(matrix[mid][0] < target){
            low = mid+1;
            return floor(matrix,low,high,target);
        }
        if(matrix[mid][0] > target){
            high = mid-1;
            return floor(matrix,low,high,target);
        }
        return -1;
    }
    static boolean BS(int[] nums, int low, int high, int target){
        if(low>high || low > nums.length || high < 0){
            return false;
        }

        int mid = low + (high-low)/2;

        if(nums[mid] == target){
            return true;
        }

        if(nums[mid] > target){
            high = mid-1;
            return BS(nums,low,high,target);
        }

        if(nums[mid] < target){
            low = mid+1;
            return BS(nums,low,high,target);
        }
        
        return false;
    }
}
