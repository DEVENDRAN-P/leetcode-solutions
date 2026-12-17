// Delete Middle Element Of A Stack [Medium]
// https://www.geeksforgeeks.org/problems/delete-middle-element-of-a-stack/

class Solution {
    public void deleteMid(Stack<Integer> s) {
        // code here
        int n = s.size()/2;
        solve(s,n,0);
        
    }
    
    public static void solve(Stack<Integer> st , int mid , int count){
        if(count == mid){
            st.pop();
            return;
        }
        
        int x = st.pop();
        solve(st,mid,count+1);
        st.push(x);
    }
}