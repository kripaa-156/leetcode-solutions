// class Solution {
//     public int maximumWealth(int[][] accounts) {
        
//         int highest=0;
//         for (int i=0;i<accounts.length;i++){
//             int sum=0;
//             for (int j=0;j<accounts[i].length;j++){
//                 sum=sum+accounts[i][j];
//             }
//             if(sum>highest){
//                 highest=sum;
//             }
//         }
//         return highest;
//     }
// }




class Solution {
    public int maximumWealth(int[][] accounts){
        int highest=0;
        for(int i=0;i<accounts.length;i++){
            int sum=0;
            for(int j=0;j<accounts[0].length;j++){
                sum+=accounts[i][j];
            }
            if(sum>highest){
                highest=sum;
            }
        }
        return highest;
    }
}




