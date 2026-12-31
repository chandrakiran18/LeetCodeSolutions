class Solution {
    public void helper(int[] nums,HashSet<List<Integer>> ans,List<Integer> sub,boolean[] check){
        if(sub.size()==nums.length){
            ans.add(new ArrayList<>(sub));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!check[i]){
                check[i]=true;
                sub.add(nums[i]);
                helper(nums,ans,sub,check);
                sub.remove(sub.size()-1);
                check[i]=false;
            }
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean check[]=new boolean[nums.length];
        HashSet<List<Integer>> set = new HashSet<>();
        helper(nums,set,new ArrayList<>(),check);
        List<List<Integer>> ans = new ArrayList<>(set);
        return ans;
    }
}