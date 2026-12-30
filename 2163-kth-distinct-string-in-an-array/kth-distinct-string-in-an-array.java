class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> lhp = new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            lhp.put(arr[i],lhp.getOrDefault(arr[i],0)+1);
        }
        for(String s : lhp.keySet()){
            if(lhp.get(s)==1){
                k--;
            }
            if(k==0){
                return s;
            }
        }
        return "";
    }
}