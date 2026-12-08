class Solution {
    public boolean isHappy(int n) {
         int slow = n;
         int fast = n;
         do {
            slow = findsquare(slow);
            fast = findsquare(findsquare(fast));
            if(slow == 1){
                return true;
            }
        }while(slow != fast);

        return false;
    }
    private int findsquare(int num) {
        int sum = 0;
        while(num > 0) {
            int rem = num % 10;
            sum += rem * rem;
            num = num/10;
        }
        return sum;
    }
}