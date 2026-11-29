class Solution {
    static int mod = 1000000007;
    public int countValidStrings(int n, int k) {
        if(k>=n){
            return (int) power(26,n);
        }
        long ans = power(26,k);
        ans = (ans*power(25,n-k))%mod;
        return (int)ans;
    }
    public long power(long a, long b){
        long result =1;
        while(b>0){
            if((b&1)==1){
                result = (result*a)%mod;
            }
            a=a*a%mod;
            b>>=1;
        }
        return result;
    }
}