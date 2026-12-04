class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int j=matrix[0].length-1,i=0;
        while(i<matrix.length){
            if(target==matrix[i][0] || target==matrix[i][j]){
                return true;
            }
            else if(target>matrix[i][0] && target<matrix[i][j]){
                if(binarySearch(matrix,i,j,target)){
                    return true;
                }
                else{
                    i++;
                }
            }
            else{
                i++;
            }
        }
        return false;
    }
    public static boolean binarySearch(int[][] matrix, int i, int j,int t){
        int l=0;
        int r=j;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(t==matrix[i][mid]){
                return true;
            }
            else if(t>matrix[i][mid]){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return false;
    }
}