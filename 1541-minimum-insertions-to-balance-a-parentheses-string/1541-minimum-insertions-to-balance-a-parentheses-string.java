class Solution {
    public int minInsertions(String s) {
        Stack<Character>stack=new Stack<>();
        int insertion=0;
        for(char ch:s.toCharArray()){
            if(ch==')'){
                if(!stack.isEmpty() && stack.peek()==')'){
                    stack.pop();
                    if(!stack.isEmpty() && stack.peek()=='('){
                        stack.pop();
                    }
                    else{
                        insertion++;
                    }
                }
                else{
                    stack.push(ch);
                }

            }
            else{
                if(!stack.isEmpty() && stack.peek()==')'){
                    stack.pop();
                    if(!stack.isEmpty() && stack.peek()=='('){
                        stack.pop();
                        insertion++;
                    }
                    else{
                        insertion+=2;
                    }
                }
                stack.push(ch);
            }
            
        }
        while(!stack.isEmpty()){
            char top=stack.pop();
            if(top==')'){
                if(!stack.isEmpty() && stack.peek()=='('){
                    stack.pop();
                    insertion++;
                }
                else{
                    insertion+=2;
                }
            }
            else{
                insertion+=2;
            }
        }
        return insertion;
    }
}