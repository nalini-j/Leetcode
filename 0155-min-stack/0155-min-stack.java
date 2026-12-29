class MinStack {

    Stack<Integer> st=new Stack<>();
    Stack<Integer> st1=new Stack<>();
    public MinStack() {

    }
    
    public void push(int value) {
        st.push(value);
        if(st1.isEmpty() || value<=st1.peek()){
            st1.push(value);
        }
    }
    
    public void pop() {
        int s=st.pop();
        if(s==st1.peek()){
            st1.pop();
        }
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return st1.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */