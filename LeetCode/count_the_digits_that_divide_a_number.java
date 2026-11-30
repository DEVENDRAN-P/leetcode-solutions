// Count the Digits That Divide a Number [Easy]
// https://leetcode.com/problems/count-the-digits-that-divide-a-number/

class Solution {
    public int countDigits(int num) {
        int tem = num;
        int count = 0;
        
        while(tem>0){
            int rem = tem%10;
           if(num%rem==0){
            count++;
           }
            tem/=10;
        }
        return count;
    }
}