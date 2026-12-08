class Solution {
    public int totalWaviness(int num1, int num2) {
        int count=0;
        for(int i=num1;i<=num2;i++){
            int x = i;
            int[] arr = new int[6];
            int j=5;
            while(x>0){
                arr[j--]=x%10;
                x=x/10;
            }
            for(int k=j+2;k<5;k++){
                if((arr[k-1]>arr[k] && arr[k]<arr[k+1])||(arr[k-1]<arr[k] && arr[k]>arr[k+1])){
                    count++;
                }
            }
        }
        return count;
    }
}