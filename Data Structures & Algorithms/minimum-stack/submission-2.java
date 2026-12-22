class MinStack {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        s1.push(val);
        if(minStack.isEmpty()){
            minStack.push(val);
        }
        else{
            minStack.push(Math.min(val,minStack.peek()));
        }
        
    }
    
    public void pop() {
        if(!s1.isEmpty()){
            s1.pop();
            minStack.pop();
        }
        
    }
    
    public int top() {
        if(!s1.isEmpty()){
            return s1.peek();

        }
        return -1;
        
        
    }
    
    public int getMin() {
        if(!minStack.isEmpty()){
            return minStack.peek();
        }
        return -1;
        
        
    }
}
