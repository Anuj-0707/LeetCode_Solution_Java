class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        LinkedHashMap<Integer,Integer> hp = new LinkedHashMap<>();
        for(int i=0;i<nums.length;i++){
            hp.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int idx = hp.get(oldVal);

            hp.remove(oldVal);
            hp.put(newVal, idx);

            nums[idx] = newVal;
        }
        return nums;
    }
}