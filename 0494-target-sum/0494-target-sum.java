class Solution {
    private int helper(int[] nums,int i,int curr,int target){
        if(i==nums.length){
            if(curr==target){
                return 1;
            }else return 0;
        }
        return helper(nums,i+1,curr+nums[i],target)+helper(nums,i+1,curr-nums[i],target);
    }
    public int findTargetSumWays(int[] nums, int target) {
        return helper(nums,0,0,target);
    }
}