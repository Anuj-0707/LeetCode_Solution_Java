class Solution {
    public String decryptMessage(String s) {
        String[]arr = s.split(" ");
        StringBuilder ans = new StringBuilder();
        for(String str : arr){
            int idx = str.indexOf('#');
            int  n = Integer.parseInt(str.substring(idx+1));
            String word = str.substring(0,idx);
            for(int i=0;i<word.length();i++){
                char ch = word.charAt(i);
                for(int j=0;j<n%26;j++){
                    ch--;
                    if(ch<'a'){
                        ch='z';
                    }
                }
                ans.append(ch);
            }
            ans.append(" ");
        }
        return ans.toString().trim();
    }
}