class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for(int i=0;i<bulbs.size();i++){
            int x =bulbs.get(i);
            if(arr[x]==1){
                arr[x]=0;
            }
            else{
                arr[x]=1;
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<101;i++){
            if(arr[i]==1){
                list.add(i);
            }
        }
        return list;
    }
}