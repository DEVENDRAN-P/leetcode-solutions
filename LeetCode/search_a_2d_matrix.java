// Search a 2D Matrix [Medium]
// https://leetcode.com/problems/search-a-2d-matrix/

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l= 0;
        int n = matrix.length;
        int m = matrix[0].length;
        int right = n*m-1;

        while(l<=right){
            int mid = l+(right-l)/2;
            int i = mid/m;
            int j = mid%m;
            if(matrix[i][j]==target){
                return true;
            }

            else if(matrix[i][j]>target){
                right = mid-1;
            }
            else{
                l = mid+1;
            }

        }
    return false;

    }
}