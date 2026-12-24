class Solution {
    public String decodeString(String s) {
        Stack<Integer>number=new Stack<>();
        Stack<String>str=new Stack<>();
        String temp="";
        int num=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }
            else if(ch=='['){
                number.push(num);
                str.push(temp);
                num=0;
                temp="";
            }
            else if(ch==']'){
                int count=number.pop();
                String prev=str.pop();
                for(int j=0;j<count;j++){
                    prev=prev+temp;
                }
                temp=prev;
            }
            else{
                temp=temp+ch;
            }
        }
        return temp;        
    }
}