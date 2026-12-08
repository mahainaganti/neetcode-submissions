class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ind = new int[2];
        for(int i = 0; i < numbers.length; i++){
            int target1 = target - numbers[i];
            int low = 0;
            int high = numbers.length-1;
            int index1 = BinarySearch(numbers, low, high, target1, i);
            if(index1 != -1){
                ind[0] = i+1;
                ind[1] = index1+1;
                return ind;
            }
            else{
                continue;
            }
        }
        return ind;
    }
    static int BinarySearch(int[] nums, int low,int high, int t, int i) {
        int mid = low + (high-low)/2;
        if(low > high){
            return -1;
        }
        if(nums[mid] == t && mid != i){
            return mid;
        }
        if(nums[mid] == t && mid == i){
            nums[mid] = nums[mid]-1;
            return BinarySearch(nums, low, high, t, i);
        }
        if(nums[mid] < t) {
            low = mid+1;
            return BinarySearch(nums, low, high, t, i);
        }
        if(nums[mid] > t){
            high = mid-1;
            return BinarySearch(nums, low, high, t, i);
        }
        return -1;
    }
}