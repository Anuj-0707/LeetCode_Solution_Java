class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long result =0 ;
        int count=1;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                count++;
            }
            else{
                result+=(long)count*(count+1)/2;
                count=1;
            }
        }
        result+=(long)count*(count+1)/2;
        return result;
    }
}