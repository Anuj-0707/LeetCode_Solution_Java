class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hp = new HashMap<>();
        int l = edges.length;
        for(int[] arr : edges){
            hp.put(arr[0], hp.getOrDefault(arr[0],0)+1);
            hp.put(arr[1], hp.getOrDefault(arr[1],0)+1);
        }
        for(Integer i : hp.keySet()){
            if(hp.get(i)==l){
                return i;
            }
        }
        return 0;
    }
}