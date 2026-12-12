class Solution {
    public boolean isPalindrome(int x) {
        int y=x;
        int reverse=0;
        if(y<0){
            return false;
        }
        while(y!=0){
            int mod=y%10;
            reverse=reverse*10+mod;
            y=y/10;
        }
        if(reverse==x){
            return true;
        }
        return false;
    }
}