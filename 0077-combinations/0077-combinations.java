class Solution {
    public void helper(int n,int i,List<List<Integer>> ans,List<Integer> temp,int k){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i>n)return;
        temp.add(i);
        helper(n,i+1,ans,temp,k);
        temp.remove(temp.size()-1);
        helper(n,i+1,ans,temp,k);
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(n,1,ans,new ArrayList<>(),k);
        return ans;
    }
}