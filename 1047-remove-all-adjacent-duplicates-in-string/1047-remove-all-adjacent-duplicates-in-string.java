// class Solution {
//     public String removeDuplicates(String s) {
//         Stack<Character>stack=new Stack<>();
//         for(int i=0;i<s.length();i++){
//             char ch=s.charAt(i);
//             if(stack.isEmpty() || stack.peek()!=ch){
//                 stack.push(ch);
//             }
//             else{
//                 stack.pop();
//             }
//         }
//         StringBuilder str=new StringBuilder();
//         for(char ch:stack){
//             str.append(ch);
//         }
//         return str.toString();
//     }
// }

class Solution {
    public String removeDuplicates(String s){
        Stack<Character>stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(stack.isEmpty() || stack.peek()!=ch){
                stack.push(ch);
            }
            else{
                stack.pop();
            }
        }
        StringBuilder str=new StringBuilder();
        for(char c:stack){
            str.append(c);
        }
        return str.toString();
    }
}