class Solution {
    static Boolean[][] dp;
    public boolean searchMatrix(int[][] matrix, int target) {
        dp = new Boolean[matrix.length][matrix[0].length];
        return Search(matrix,0,0,target);
    }
    public boolean Search(int[][] matrix, int i, int j, int t){
        if(i>=matrix.length||j>=matrix[0].length){
            return false;
        }
        if(dp[i][j]!=null){
            return dp[i][j];
        }
        if(matrix[i][j]==t){
            return true;
        }
        return dp[i][j]=Search(matrix,i+1,j,t)||Search(matrix,i,j+1,t)||Search(matrix,i+1,j+1,t);
    }
}