class Solution {
    public int missingNumber(int[] nums){
        int i=0;
        int n=nums.length;
        while(i<n){
            int correct=nums[i];
            if(nums[i]<n && nums[i]!=i){
                swap(nums,i,correct);
            }
            else{
                i++;
            }
        }
        int j=0;
        while(j<n){
            if(nums[j]!=j){
                return j;
            }
            else{
                j++;
            }
        }
        return n;
    }
    public static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}












// import java.util.HashMap;
// class Solution {
//     public int missingNumber(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i];
//             if(nums[i]<nums.length && nums[i]!=nums[correct]){
//                 swap(nums,i,correct);
//             }
//             else{
//                 i++;
//             }
//         }
//         for(int j=0;j<nums.length;j++){
//             int correct=j;
//             if(nums[j]!=correct){
//                 return correct;
//             }
//         }
//         return nums.length;
        
//     }
//     static void swap(int[] arr, int i, int correct){
//         int temp=arr[i];
//         arr[i]=arr[correct];
//         arr[correct]=temp;
//     }
// }

















// // int n=nums.length;
//         // int nSums=n * (n+1) /2;
//         // int sum=0;
//         // for(int i=0;i<n;i++){
//         //     sum+=nums[i];
//         // }
//         // return nSums-sum;



// // HashMap<Integer, Integer> map=new HashMap<>();
// //         for (int num:nums){
// //             map.put(num,map.getOrDefault(num,0)+1);
// //         }
// //         for(int i=0;i<=nums.length;i++){
// //             if(!map.containsKey(i)){
// //                 return i;
// //             }
// //         }
// //         return -1;