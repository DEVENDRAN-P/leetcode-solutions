// First Matching Character From Both Ends [Easy]
// https://leetcode.com/problems/first-matching-character-from-both-ends/

class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int n= s.length();
        int right = n-1;
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)){
                left++;
                right--;
            }
            else if(s.charAt(left) == s.charAt(right)){
                return left;
            }
        }

        return -1;
    }
}