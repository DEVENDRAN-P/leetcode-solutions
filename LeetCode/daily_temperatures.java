// Daily Temperatures [Medium]
// https://leetcode.com/problems/daily-temperatures/

class Solution {
    public int[] dailyTemperatures(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int[] res = new int[n];
        for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<= nums[i]){
                st.pop();
            }
            res[i] = st.isEmpty()?0:st.peek()-i;
            st.push(i);
        }
        return res;
    }
}