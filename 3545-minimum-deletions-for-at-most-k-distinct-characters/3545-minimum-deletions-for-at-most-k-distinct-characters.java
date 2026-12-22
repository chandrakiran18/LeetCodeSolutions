class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        List<Integer> counts = new ArrayList<>(map.values());
        if(counts.size()<=k)return 0;
        Collections.sort(counts);
        int diff=counts.size()-k;
        int n=counts.size()-1;
        int ans=0;
        for(int i=0;i<diff;i++){
            ans+=counts.get(i);
        }
        return ans;
    }
}