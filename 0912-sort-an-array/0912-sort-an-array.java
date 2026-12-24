class Solution {
    public void merge(int[] arr,int low,int mid,int high){
        int i=low;
        int j=mid+1;
        int k=0;
        int[] temp=new int[high-low+1];
        while(i<=mid && j<=high){
            if(arr[i]>arr[j]){
                temp[k++]=arr[j++];
            }else{
                temp[k++]=arr[i++];
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=high){
            temp[k++]=arr[j++];
        }
        for (int p = 0; p < temp.length; p++) {
            arr[low + p] = temp[p];
        }
    }

    public void mergeSort(int[] arr,int l,int r){
        if(l>=r)return;
        int mid=l+(r-l)/2;
        mergeSort(arr,l,mid);
        mergeSort(arr,mid+1,r);
        merge(arr,l,mid,r); 
    }
    public int[] sortArray(int[] nums) {
        int l=0;
        int r=nums.length-1;
        mergeSort(nums,l,r);
        return nums;
    }
}