class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        int j=0;
        while(sb.length()<n && j<words.length){
            sb.append(words[j++]);
        }
        String str = sb.toString();
        if(n!=str.length()){
            return false;
        }
        for(int i=0;i<n;i++){
            if(s.charAt(i)!=str.charAt(i)){
                return false;
            }
        }
        return true;
    }
}