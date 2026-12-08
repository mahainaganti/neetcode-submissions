class Solution {
    public double myPow(double x, int n) {
        double a;
        if(x>=0){
            a = Math.exp(n*Math.log(x));
        }else if(n%2==0){
            a = Math.exp(n*Math.log(-1*x));
        }else{
            a = -Math.exp(n*Math.log(-1*x));
        }

        return a;
    }
}