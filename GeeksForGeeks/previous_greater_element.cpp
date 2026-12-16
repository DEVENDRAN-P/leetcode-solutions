// Previous Greater Element [Medium]
// https://www.geeksforgeeks.org/problems/previous-greater-element/

class Solution {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        // code here
            int n = arr.length;
        
        ArrayList<Integer> pge = new ArrayList<>(Collections.nCopies(n,-1));
        Stack<Integer> st = new Stack<>();
    
        for(int i = 0;i<n;i++){
            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            pge.set(i,st.isEmpty()?-1 : st.peek());
            st.push(arr[i]);
        }
        
        return pge;
    }
}