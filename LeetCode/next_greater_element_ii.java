// Next Greater Element II [Medium]
// https://leetcode.com/problems/next-greater-element-ii/

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int  n = nums.length;
        int[] arr = Arrays.copyOf(nums,n*2);
        System.arraycopy(nums,0,arr,nums.length,nums.length);
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();
        int m = arr.length;
        for(int i = m-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            if(i<n){
            res[i] = st.isEmpty()?-1 : st.peek();
            }
            st.push(arr[i]);
        }
        return res;
    }
}