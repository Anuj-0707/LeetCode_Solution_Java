class Solution {
    public int subtractProductAndSum(int n) {
        if(n<10){
            return 0;
        }
        if(n%10==0){
            return -sum(n);
        }
        return prod(n)-sum(n);
    }
    public int prod(int n){
        int pr=1;
        while(n>0){
            pr*=(n%10);
            n/=10;
        }
        return pr;
    }
    public int sum(int n){
        int s=0;
        while(n>0){
            s+=(n%10);
            n/=10;
        }
        return s;
    }
}