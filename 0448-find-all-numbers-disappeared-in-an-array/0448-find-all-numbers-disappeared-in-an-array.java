class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer>list=new ArrayList<>();
        int n=nums.length;
        int i=0;
        while(i<n){
            int correct=nums[i]-1;
            if(nums[i]!=nums[correct]){
                swap(nums,i,correct);
            }
            else{
                i++;
            }
        }
        for(int j=0;j<n;j++){
            if(nums[j]!=j+1){
                list.add(j+1);
            }
        }
        return list;
    }
    public static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}


















// class Solution {
//     public List<Integer> findDisappearedNumbers(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i]-1;
//             if(nums[i]!=nums[correct]){
//                 swap(nums,i,correct);
//             }
//             else{
//                 i++;
//             }
//         }
//         ArrayList<Integer>list=new ArrayList<>();
//         for(int index=0;index<nums.length;index++){
//             if(nums[index]!=index+1){
//                 list.add(index+1);
//             }
//         }
//         return list;
//     }
//     static void swap(int nums[], int start, int end){
//         int temp=nums[start];
//         nums[start]=nums[end];
//         nums[end]=temp;
//     }
// }














// //     int i=0;
//     //     while(i<nums.length){
//     //         int correct=nums[i]-1;
//     //         if(nums[i]!=nums[correct]){
//     //             swap(nums,i,correct);
//     //         }
//     //         else{
//     //             i++;
//     //         }
//     //     }
//     //     List<Integer>ans=new ArrayList<>();
//     //     for(int index=0;index<nums.length;index++){
//     //         if(nums[index]!=index+1){
//     //             ans.add(index+1);
//     //         }
//     //     }
//     //     return ans;
//     // }

//     // void swap(int[] arr, int start, int end){
//     //     int temp=arr[start];
//     //     arr[start]=arr[end];
//     //     arr[end]=temp;
//     // }