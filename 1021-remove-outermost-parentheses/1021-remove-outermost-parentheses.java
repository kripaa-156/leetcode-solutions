class Solution {
    public String removeOuterParentheses(String s) {
        int count1=0;
        int count2=0;
        StringBuilder str=new StringBuilder ();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                count1++;
                if(count1>1){
                    str.append(ch);
                }
            }
            else{
                count2++;
                if(count2<count1){
                    str.append(ch);
                }
            }
            if(count1==count2){
                count1=0;
                count2=0;
            }
        }
        return str.toString();
    }
}