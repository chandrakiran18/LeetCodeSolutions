class Solution {
    public void helper(int[] nums,int i,List<List<Integer>> ans,List<Integer> sub,int t){
        if(t==0){
            ans.add(new ArrayList<>(sub));
            return;
        }
        if(t<0 || i>nums.length-1)return;
        sub.add(nums[i]);
        helper(nums,i+1,ans,sub,t-nums[i]);
        sub.remove(sub.size()-1);
        while(i<nums.length-1 && nums[i]==nums[i+1])i++;
        helper(nums,i+1,ans,sub,t);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub=new ArrayList<>();
        helper(candidates,0,ans,sub,target);
        return ans;
    }
}