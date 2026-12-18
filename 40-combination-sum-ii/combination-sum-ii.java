class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        Arrays.sort(candidates);
        helper(0,candidates,l,list,0,target);
        return list;
    }
    public void helper(int i, int[] candidates,List<Integer> l,List<List<Integer>> list, int sum, int t){
        if(sum==t){
            list.add(new ArrayList<>(l));
            return;
        }
        for(int j=i;j<candidates.length;j++){
            if(j>i && candidates[j]==candidates[j-1]){
                continue;
            }
            if(sum+candidates[j]>t){
                break;
            }
            if(sum+candidates[j]<=t){
                l.add(candidates[j]);
                helper(j+1,candidates,l,list,sum+candidates[j],t);
                l.remove(l.size()-1);
            }
        }
    }
}