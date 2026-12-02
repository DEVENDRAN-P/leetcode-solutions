// House Robber [Medium]
// https://leetcode.com/problems/house-robber/

class Solution {
    public int rob(int[] nums) {
        int prev = 0;
        int max = 0;
        for(int curr : nums){
          int tem = Math.max(max,prev+curr);
          prev = max;
          max = tem;
        }

        return max;
    }
}