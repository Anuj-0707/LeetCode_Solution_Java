class Solution {
    public int longestArithmetic(int[] nums) {
        int n= nums.length;
        int max_len=2;
        int result = 3;
        for(int i=2;i<n;i++){
            if((nums[i]-nums[i-1])==(nums[i-1]-nums[i-2])){
                max_len++;
            }
            else{
                max_len=2;
            }
            result = Math.max(result, Math.min(max_len+1,n));
        }
        for(int i=1;i+1<n;i++){
            int d = (nums[i+1]-nums[i-1]);
            if(d%2!=0){
                continue;
            }
            d=d/2;
            if(nums[i-1]+d==nums[i]){
                continue;
            }
            int left=1;
            for(int j=i-1;j>0 &&(nums[j]-nums[j-1])==d;j--){
                left++;
            }
            int right=1;
            for(int j=i+1;j<n-1 &&(nums[j+1]-nums[j])==d;j++){
                right++;
            }
            result=Math.max(result,left+1+right);
        }
        return result;
    }
}