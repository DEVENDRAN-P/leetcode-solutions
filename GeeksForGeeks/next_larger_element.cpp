// Next Larger Element [Medium]
// https://www.geeksforgeeks.org/problems/next-larger-element/

class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        ArrayList<Integer> res = new ArrayList<>(Collections.nCopies(n, -1));
        for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            
            res.set(i, st.isEmpty()?-1 : st.peek());
            
            st.push(arr[i]);
        }
        return res;
    }
}