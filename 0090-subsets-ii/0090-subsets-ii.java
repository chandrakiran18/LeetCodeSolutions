class Solution {
    private void helper(int[] nums,int i,HashSet<List<Integer>> set,List<Integer> temp){
        if(i==nums.length){
            set.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        helper(nums,i+1,set,temp);
        temp.remove(temp.size()-1);
        helper(nums,i+1,set,temp);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        HashSet<List<Integer>> set=new HashSet<>();
        List<Integer> temp=new ArrayList<>();
        Arrays.sort(nums);
        helper(nums,0,set,temp);
        List<List<Integer>> ans=new ArrayList<>(set);
        return ans;
    }
}