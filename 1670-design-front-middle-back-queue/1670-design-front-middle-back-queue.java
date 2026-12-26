class FrontMiddleBackQueue {
    LinkedList<Integer>left;
    LinkedList<Integer>right;
    public FrontMiddleBackQueue() {
        left=new LinkedList<>();        
        right=new LinkedList<>();        
    }
    public void balance(){
        if(left.size()>right.size()+1){
            right.addFirst(left.removeLast());
        }
        else if(right.size()>left.size()){
            left.addLast(right.removeFirst());
        }
    }
    public void pushFront(int val) {
        left.addFirst(val);
        balance();
    }
    
    public void pushMiddle(int val) {
        if(left.size()>right.size()){
            right.addFirst(left.removeLast());
        }
        left.addLast(val);
    }
    
    public void pushBack(int val) {
        right.addLast(val);
        balance();
    }
    
    public int popFront() {
        if(left.isEmpty()) return -1;
        int temp=left.removeFirst();
        balance();
        return temp;
    }
    
    public int popMiddle() {
        if(left.isEmpty()) return -1;
        int temp=left.removeLast();
        balance();
        return temp;
    }
    
    public int popBack() {
        int temp;
        if(left.isEmpty()) return -1;
        if(right.isEmpty()){
            temp=left.removeLast();
        }
        else{
            temp=right.removeLast();
        }
        balance();
        return temp;
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */