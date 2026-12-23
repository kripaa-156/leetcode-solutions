class CustomStack {
    Stack<Integer>stack;
    Stack<Integer>stack2;
    int maxSize;
    public CustomStack(int maxSize) {
        this.maxSize=maxSize;
        stack=new Stack<>();
        stack.ensureCapacity(maxSize);
        stack2=new Stack<>();
        stack2.ensureCapacity(maxSize);
    }
    
    public void push(int x) {
        if(stack.size()<maxSize){
            stack.push(x);
        }
    }
    
    public int pop() {
        if(!stack.isEmpty()){
            return stack.pop();
        }
        else{
            return -1;
        }
    }
    
    public void increment(int k, int val) {
        while(!stack.isEmpty()){
            stack2.push(stack.pop());
        }
        while(k>0){
            if(stack2.isEmpty()){
                break;
            }
            int temp=stack2.pop();
            stack.push(temp+val);
            k--;
            
        }
        while(!stack2.isEmpty()){
            stack.push(stack2.pop());
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */