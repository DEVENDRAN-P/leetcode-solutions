// Immediate Smaller Element [Medium]
// https://www.geeksforgeeks.org/problems/immediate-smaller-element/

class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        // code here
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        ArrayList<Integer> gfg = new ArrayList<>(Collections.nCopies(n,-1));
        
        for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()>=arr[i]){
                st.pop();
            }
            gfg.set(i,st.isEmpty()?-1 : st.peek());
            st.push(arr[i]);
            
        }
        return gfg;
    }
}