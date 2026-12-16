// Number Of Occurrence [Medium]
// https://www.geeksforgeeks.org/problems/number-of-occurrence/

class Solution {
    static int first(int[] arr , int t){
        int left = 0;int right = arr.length-1;
        int an = -1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(arr[mid] == t){
                an = mid;
                right = mid-1;
            }
            else if(arr[mid]<t){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
            
        }
        
        return an;
    }
    
     static int last(int[] arr , int t){
        int left = 0;int right = arr.length-1;
        int an = -1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(arr[mid] == t){
                an = mid;
                left = mid+1;
            }
            else if(arr[mid]<t){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
            
        }
        return an;
    }
    
    int countFreq(int[] arr, int target) {
        // code here
        int a1 = first(arr,target);
        int a2 = last(arr,target);
        if(a1 == -1){
            return 0;
        }
        
        return a2-a1+1;
    }
}
