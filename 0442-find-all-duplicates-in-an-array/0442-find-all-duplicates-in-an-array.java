class Solution {
    public List<Integer> findDuplicates(int[] nums) {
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
                list.add(nums[j]);
            }
        }
        return list;
    }
    static void swap(int[] nums, int i, int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}












// class Solution {
//     public List<Integer> findDuplicates(int[] nums) {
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
//         List<Integer>ans=new ArrayList<>();
//         for(int index=0;index<nums.length;index++){
//             if (nums[index]!=index+1){
//                 ans.add(nums[index]);
//             }
//         }
//         return ans;
//     }

//     void swap(int[]arr, int start, int end){
//         int temp=arr[start];
//         arr[start]=arr[end];
//         arr[end]=temp;
//     }
// }