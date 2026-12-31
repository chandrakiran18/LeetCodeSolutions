class Solution {
    public void helper(List<String> ans, String s,int i,String curr){
        if(i==s.length()){
            ans.add(curr);
            return;
        }
        if(Character.isLetter(s.charAt(i))){
            helper(ans,s,i+1,curr+Character.toUpperCase(s.charAt(i)));
            helper(ans,s,i+1,curr+Character.toLowerCase(s.charAt(i)));
        }else{
            helper(ans,s,i+1,curr+s.charAt(i));
        }
    }
    public List<String> letterCasePermutation(String s) {
        List<String> ans=new ArrayList<>();
        helper(ans,s,0,"");
        return ans;
    }
}