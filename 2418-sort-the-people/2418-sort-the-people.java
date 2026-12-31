class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=names.length;
        for(int i=0;i<n;i++){
            int maxIndex=i;
            int max=heights[i];
            for(int j=i+1;j<n;j++){
                if(heights[j]>max){
                    max=heights[j];
                    maxIndex=j;
                }
            }
            int temp=heights[i];
            heights[i]=heights[maxIndex];
            heights[maxIndex]=temp;
            String t=names[i];
            names[i]=names[maxIndex];
            names[maxIndex]=t;
        }
        return names;
    }
}