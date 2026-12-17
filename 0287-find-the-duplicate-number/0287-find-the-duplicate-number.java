class Solution {
    public int findDuplicate(int[] nums) {
        int i=0;
        int n=nums.length;
        while(i<n){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct]){
                swap(nums,i,correct);
            }
            else{
                i++;
            }
        }
        return nums[n-1];
    }
    public static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}


// class Solution {
//     public int findDuplicate(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i]-1;
//             if (nums[i]!=nums[correct]){
//                 swap(nums,i,correct);
//             }
//             else{
//                 i++;
//             }
//         }
//         return nums[nums.length-1];
//     }
//     void swap(int[] arr, int start, int end){
//         int temp=arr[start];
//         arr[start]=arr[end];
//         arr[end]=temp;
//     }
// }