class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        sort(nums,temp,0,n-1);
        long mul1 = (long)nums[0]*nums[1];
        long mul2 = (long)nums[n-1]*nums[n-2];
        long mul3 = (long)nums[0]*nums[n-1];
        return Math.max(Math.max(Math.abs(mul1),Math.abs(mul2)),Math.abs(mul3))*100000L;
    }
    public void sort(int[] nums, int[] temp, int l, int r){
        if(l>=r){
            return;
        }
        int mid = l+(r-l)/2;
        sort(nums, temp, l, mid);
        sort(nums, temp, mid+1, r);
        merge(nums, temp, l, mid, r);
    }
    public void merge(int[] nums, int[] temp, int l, int mid, int r){
        int i=l,k=l,j=mid+1;
        while(i<=mid && j<=r){
            if(nums[i]<=nums[j]){
                temp[k++]=nums[i++];
            }
            else{
                temp[k++]=nums[j++];
            }
        }
        while(j<=r){
            temp[k++]=nums[j++];
        }
        while(i<=mid){
            temp[k++]=nums[i++];
        }
        for(int t=l;t<=r;t++){
            nums[t]=temp[t];
        }
    }
}