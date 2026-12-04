class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return find(nums,0,target,0);
    }
    public int find(int[] nums,int index, int target, int sum){
        if(index==nums.length){
            if(sum==target){
                return 1;
            }
            return 0;
        }
        int plus=find(nums,index+1,target,sum+nums[index]);
        int minus=find(nums,index+1,target,sum-nums[index]);
        return plus+minus;
    }
}