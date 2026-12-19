class Solution {
    public boolean isHappy(int n){
        int fast=n;
        int slow=n;
        do{
            slow=square(slow);
            fast=square(square(fast));
        }while(slow!=fast);
        if(slow==1){
            return true;
        }
        return false;
    }
    private int square(int n){
        int ans=0;
        while(n>0){
            int rem=n%10;
            ans+=rem*rem;
            n=n/10;
        }
        return ans;
    }
}











// class Solution {
//     public boolean isHappy(int n) {
//         HashSet<Integer> set=new HashSet<>();
//         while(n!=1){
//             if(set.contains(n)){
//                 return false;
//             }
//             int sum=0;
//             set.add(n);
//             while(n>0){
//                 int digit=n%10;
//                 sum+=digit*digit;
//                 n=n/10;
//             }
//             n=sum;
//         }
//         return true;
//     }
// }