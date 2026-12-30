class Solution {
    public void helper(int i,List<List<Integer>> ans,List<Integer> sub,int t,int k){
        if(t==0 && sub.size()==k){
            ans.add(new ArrayList<>(sub));
            return;
        }
        if(t<0 || i>9 || sub.size()>k)return;
        sub.add(i);
        helper(i+1,ans,sub,t-i,k);
        sub.remove(sub.size()-1);
        helper(i+1,ans,sub,t,k);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans =new ArrayList<>();
        helper(1,ans,new ArrayList<>(),n,k);
        return ans;
    }
}