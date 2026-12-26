// class Solution {
//     public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
//         List<Boolean> list=new ArrayList<>();
//         int max=0;
//         for(int i=0;i<candies.length;i++){
//             if(candies[i]>max){
//                 max=candies[i];
//             }
//         }
//         for(int i=0;i<candies.length;i++){
//             int sum=candies[i]+extraCandies;
//             if (sum<max){
//                 list.add(false);
//             }
//             else{
//                 list.add(true);
//             }
//         }
        
//         return list;
//     }
// } 

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean>list=new ArrayList<>();
        int max=candies[0];
        for(int i=0;i<candies.length;i++){
            if(candies[i]>max){
                max=candies[i];
            }
        }
        for(int i=0;i<candies.length;i++){
            if(candies[i]+extraCandies>=max){
                list.add(true);
            }
            else{
                list.add(false);
            }
        }
        return list;
    }
}











