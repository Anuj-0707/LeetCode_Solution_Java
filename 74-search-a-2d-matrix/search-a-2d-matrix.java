class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0;
        int r = matrix.length*matrix[0].length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            int i= mid/matrix[0].length;
            int j=mid%matrix[0].length;
            if(target==matrix[i][j]){
                return true;
            }
            else if(target>matrix[i][j]){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return false;
    }
}