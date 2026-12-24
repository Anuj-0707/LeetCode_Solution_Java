class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> list = new ArrayList<>();
        int n = nums.length;
        if(n == 0) return list;
        int i = nums[0];
        int k = 0;
        int j = 0;
        while(j < n){
            if(nums[j] == i){
                i++;
                j++;
            }
            else{
                if(k == j-1){
                    list.add(String.valueOf(nums[k]));
                }
                else{
                    list.add(nums[k] + "->" + nums[j-1]);
                }

                k = j;
                i = nums[j];
            }
        }

        if(k == j-1){
            list.add(String.valueOf(nums[k]));
        }
        else{
            list.add(nums[k] + "->" + nums[j-1]);
        }

        return list;
    }
}