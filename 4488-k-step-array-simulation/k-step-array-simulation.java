class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        while(k-->0){
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i]=nums[i];
            }
            for(int i=0;i<n;i++){
                if(i>0 && nums[i] > nums[i - 1]){
                    arr[i]++;
                }
                if(i < n - 1 && nums[i] <= nums[i + 1]){
                    arr[i]--;
                }
            }
            nums=arr;
        }
        return nums;
    }
}