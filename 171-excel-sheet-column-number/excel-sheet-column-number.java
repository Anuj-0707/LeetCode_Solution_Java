class Solution {
    public int titleToNumber(String columnTitle) {
        int n = columnTitle.length();
        int ans=0;
        int x=0;
        for(int i=n-1;i>=0;i--){
            ans+=(columnTitle.charAt(i)-'@')*(int)Math.pow(26,x++);
        }
        return ans;
    }
}