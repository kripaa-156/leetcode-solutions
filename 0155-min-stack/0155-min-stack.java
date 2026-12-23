import java.util.*;

class MinStack {
    Stack<Integer>minStack;
    Stack<Integer>stack;

    public MinStack() {
        stack=new Stack<>();
        minStack=new Stack<>();
    }

    public void push(int val) {
        minStack.push(val);
        if(stack.isEmpty() || val<=stack.peek()){
            stack.push(val);
        }
    }

    public void pop() {
        int removed=minStack.pop();
        if(removed==stack.peek()){
            stack.pop();
        }

    }
    public int top() {
        return minStack.peek();
    }

    public int getMin() {
        return stack.peek();
    }
}