// Median In A Row Wise Sorted Matrix [Medium]
// https://www.geeksforgeeks.org/problems/median-in-a-row-wise-sorted-matrix/

class Solution {
    public int median(int[][] mat) {
        // code here
        int n = mat.length;
        List<Integer> arr = new ArrayList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<mat[0].length;j++){
                arr.add(mat[i][j]);
            }
        }
        
        Collections.sort(arr);
        int ans = arr.size()/2;
        return arr.get(ans);
    }
}