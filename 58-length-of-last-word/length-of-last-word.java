class Solution {
    public int lengthOfLastWord(String s) {
        String str=s.trim();
        int n=str.length();
        int count=0;
        int i=n-1;
        //for(int i=n-1;i>=0;i--){
        while(i>=0){
            char ch=str.charAt(i);
            if(ch==' '){
                break;
            }
            count++;
            i--;
        }
        return count;
    }
}