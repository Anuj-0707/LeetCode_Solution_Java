class Solution {
    public int secondHighest(String s) {
        int[] arr = new int[10];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='0'&&ch<='9'){
                arr[ch-'0']++;
            }
        }
        int t=2;
        for(int i=9;i>=0;i--){
            if(arr[i]>0){
                t--;
                if(t==0){
                    return i;
                }
            }
        }
        return -1;
    }
}