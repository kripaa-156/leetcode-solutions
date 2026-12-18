class Solution {
    public int[] findErrorNums(int[] nums) {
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
        for(int j=0;j<n;j++){
            if(nums[j]!=j+1){
                return new int[]{nums[j],j+1};
            }
        }
        return new int[]{-1,-1};
    }
    static void swap(int[] nums,int start, int end){
        int temp=nums[start];
        nums[start]=nums[end];
        nums[end]=temp;
    }
}


//int index=0;
    //     while(index<nums.length){
    //         int correct=nums[index]-1;
    //         if(nums[index]!=nums[correct]){
    //             swap(nums,index,correct);
    //         }else{
    //             index++;
    //         }
    //     }
        
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]!=i+1){
    //             return new int[]{nums[i],i+1};
    //         }
    //     }
    //     return new int[]{-1,-1};
    // }
    // static void swap(int[] nums,int start, int end){
    //     int temp=nums[start];
    //     nums[start]=nums[end];
    //     nums[end]=temp;











    

//     int i=0;
    //     while(i<nums.length){
    //         int correct=nums[i]-1;
    //         if (nums[i]!=nums[correct]){
    //             swap(nums,i,correct);
    //         }
    //         else{
    //             i++;
    //         }
    //     }
    //     for (int index=0;index<nums.length;index++){
    //         if (nums[index]!=index+1){
    //             return new int[] {nums[index],index+1};
    //         }
    //     }
    //     return new int[]{-1,-1};
    // }
    // void swap(int[] arr, int start, int end){
    //     int temp=arr[start];
    //     arr[start]=arr[end];
    //     arr[end]=temp;