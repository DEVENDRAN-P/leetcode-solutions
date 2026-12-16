// Search a 2D Matrix II [Medium]
// https://leetcode.com/problems/search-a-2d-matrix-ii/

class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int r = 0;
        int n = mat.length;
        int m = mat[0].length;
        int c = m-1;

        while(r<n && c>=0){
            if(mat[r][c]==target){
                return true;
            }

            else if(mat[r][c]<target){
                r+=1;
            }

            else if(mat[r][c] > target){
                c-=1;
            }
        }
        return false;
    }
}