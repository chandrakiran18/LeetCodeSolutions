class Solution {
    private void helper(int[] nums,int i,List<List<Integer>> ans,List<Integer> temp){
        if(i==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        helper(nums,i+1,ans,temp);
        temp.remove(temp.size()-1);
        while(i<nums.length-1 && nums[i]==nums[i+1])i++;
        helper(nums,i+1,ans,temp);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> temp=new ArrayList<>();
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        helper(nums,0,ans,temp);
        return ans;
    }
}