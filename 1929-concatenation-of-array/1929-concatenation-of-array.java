// class Solution {
//     public int[] getConcatenation(int[] nums) {
//         int n=nums.length;
//         int ans[]=new int[2*n];
//         for (int i=0;i<n;i++){
//             ans[i]=nums[i];
//             ans[i+n]=nums[i];
//         }
//         return ans;
//     }
// }
// int n=nums.length;
        // int ans[]=new int [2*n];
        // for(int i=0;i<n;i++){
        //     ans[i]=nums[i];
        //     ans[i+n]=nums[i];
        // }
        // return ans;




class Solution {
    public int[] getConcatenation(int[] nums){
        int[] arr=new int[nums.length*2];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[i];
            arr[nums.length+i]=nums[i];
        }
        return arr;
    }
}






