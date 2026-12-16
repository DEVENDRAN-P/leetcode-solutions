// Previous Smaller Element [Medium]
// https://www.geeksforgeeks.org/problems/previous-smaller-element/

class Solution {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
        // code here
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        ArrayList<Integer> gfg = new ArrayList<>();
        
        for(int i = 0;i<n;i++){
            while(!st.isEmpty() && st.peek()>=arr[i]){
                st.pop();
            }
            
            gfg.add(st.isEmpty()?-1 : st.peek());
            st.push(arr[i]);
        }
        
        return gfg;
    }
}