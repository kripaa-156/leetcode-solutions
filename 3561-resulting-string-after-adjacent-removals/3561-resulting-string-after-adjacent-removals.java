class Solution {
    public String resultingString(String s) {
        StringBuilder str=new StringBuilder(s);
        answer(str,0);
        return str.toString();
    }
    public StringBuilder answer(StringBuilder str, int index){
        if(str.length()<=1 || index==str.length()-1){
            return str;
        }
        if(str.charAt(index)-str.charAt(index+1)==1 || str.charAt(index)-str.charAt(index+1)==-1 || str.charAt(index)-str.charAt(index+1)==25 || str.charAt(index)-str.charAt(index+1)==-25){
            return answer(str.delete(index,index+2),Math.max(0,index-1));
        }
        return answer(str,index+1);
    }
}