class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]","");
        int f = 0;
        int l = s.length()-1;
        System.out.println(s);
        while(f<l){
            if(s.charAt(f) == s.charAt(l)){
                f++;
                l--;
            }else{
                return false;
            }
        }
        return true;
    }
}
