// Sort an Array [Medium]
// https://leetcode.com/problems/sort-an-array/

class Solution {
    public static void mergeSort(int[] nums , int left , int right){
        if(left>=right) return;
        int mid = left+(right-left)/2;
        mergeSort(nums,left,mid);
        mergeSort(nums,mid+1,right);
        merge(nums,left,mid,right);
    }

    public static void merge(int[] nums , int left , int mid , int right){
        int[] temp = new int[right-left+1];
        int low = left;
        int high = mid + 1;
        int ptr = 0;

        while(low<=mid && high <= right){
            if(nums[low]<=nums[high]){
                temp[ptr++]= nums[low++];
            }
            else{
                temp[ptr++] = nums[high++];
            }
        }

        while(low<= mid)
        {
            temp[ptr++] = nums[low++];
        }
        while(high <= right){
            temp[ptr++] = nums[high++];
        }

        for(int i = 0;i<temp.length;i++){
            nums[left+i] = temp[i]; 
        }
        

    }
    public int[] sortArray(int[] nums) {
      mergeSort(nums,0,nums.length-1);
      return nums;
    }
}