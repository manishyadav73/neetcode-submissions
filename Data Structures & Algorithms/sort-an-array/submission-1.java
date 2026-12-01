class Solution {
    public int[] sortArray(int[] nums) {
        int n=nums.length;
        if(nums.length<2)return nums;
       
       int arr[]=new int[n];
       for(int i=0;i<n-1;i++){
         int min=i;

         for(int j=i+1;j<n;j++){
            if(nums[min]>=nums[j]){
                int temp=nums[min];
                nums[min]=nums[j];
                nums[j]=temp;

            }
         }
         for(int k=0;k<n;k++){
            arr[k]=nums[k];
         }

       }
       return arr;
    }
}