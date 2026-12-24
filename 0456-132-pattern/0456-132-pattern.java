class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer>stack=new Stack<>();
        int temp=Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--){
            int num=nums[i];
            if(temp>num){
                return true;
            }
            while(!stack.isEmpty() && stack.peek()<num){
                temp=stack.pop();
            }
            stack.push(num);
        }
        return false;
    }
}