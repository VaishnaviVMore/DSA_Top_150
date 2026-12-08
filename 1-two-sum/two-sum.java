class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int left=0; int right=1;
        while(left <= n-1){
            for(int i=right;i<n;i++){
                if(nums[left]+nums[i]==target){
                    return new int[]{left, i};
                }
            }
            left++;
            right=left+1;
        }
        return new int[]{-1,-1};
    }
    
}