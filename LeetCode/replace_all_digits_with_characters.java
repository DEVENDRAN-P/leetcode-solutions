// Replace All Digits with Characters [Easy]
// https://leetcode.com/problems/replace-all-digits-with-characters/

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb  = new StringBuilder(s);
        for(int i = 1;i<s.length();i++){
            char ch1 = s.charAt(i);
            char ch0 = s.charAt(i-1);
            if(Character.isDigit(ch1)){
                sb.setCharAt(i,(char)(ch0+(ch1-'0')));
            }
        }

        return sb.toString();
    }
}