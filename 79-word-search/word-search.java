class Solution {
    public boolean exist(char[][] board, String word) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(helper(0,i,j,board,word,sb)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean helper(int x,int i, int j, char[][] board, String word, StringBuilder sb){
        if(i<0||j<0||i>=board.length||j>=board[0].length||sb.length()>word.length()||x>=word.length()){
            return false;
        }
        if(board[i][j]=='@'){
            return false;
        }
        if(board[i][j]!=word.charAt(x)){
            return false;
        }
        sb.append(board[i][j]);
        char ch = board[i][j];
        board[i][j]='@';
        if(sb.toString().equals(word)){
            return true;
        }
        boolean found= helper(x+1,i,j+1,board,word,sb)||helper(x+1,i,j-1,board,word,sb)||helper(x+1,i+1,j,board,word,sb)||helper(x+1,i-1,j,board,word,sb);
        board[i][j]=ch;
        sb.deleteCharAt(sb.length()-1);
        return found;
    }
}