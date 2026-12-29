class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        solve(ans,list,nums);
        return ans;
    }
    public static void solve(List<List<Integer>> ans,List<Integer> list, int[] nums){
        if(list.size()==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!list.contains(nums[i])){
                list.add(nums[i]);
                solve(ans,list,nums);
                list.remove(list.size()-1);
            }
        }
    }
}