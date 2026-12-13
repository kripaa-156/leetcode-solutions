class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch>=97 && ch<=122){
                continue;
            }
            else{
                char newC=(char)(str.charAt(i-1)+(ch-'0'));
                str.setCharAt(i,newC);
            }
        }
        return str.toString();
    }
}