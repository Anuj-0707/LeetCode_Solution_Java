class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int max_len = 1;
        int result =1;
        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i]){
                max_len++;
            }
            else{
                max_len=1;
            }
            result = Math.max(result,Math.min(max_len+1, n));
        }
        if(n<=2){
            return result;
        }
        for(int i=1;i<n-1;i++){
            if(nums[i]>=nums[i-1] && nums[i]<=nums[i+1]){
                continue;
            }
            int left=1;
            for(int j=i-1;j>0 && nums[j]>=nums[j-1];j--){
                left+=1;
            }
            int right=0;
            if(nums[i+1]>=nums[i-1]){
                right=1;
                for(int j=i+1;j<n-1 && nums[j]<=nums[j+1];j++){
                    right+=1;
                }
            }
            result = Math.max(result,left+1+right);
        }
        return result;
    }
}