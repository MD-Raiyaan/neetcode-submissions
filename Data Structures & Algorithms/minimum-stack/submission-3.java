class MinStack {
    long min;
    Stack<Long>st;
    
    public MinStack() {
        st=new Stack<>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push(0L);
            min=val;
        }else{
            st.push(val-min);
            if(val<min)min=val;
        }
    }
    
    public void pop() {
        long popped=st.pop();
        if(popped<0)min=min-popped;
    }
    
    public int top() {
        long val=st.peek();
        if(val>=0){
            return (int)(val+min);
        }else{
            return (int)min;
        }
    }
    
    public int getMin() {
        return (int)min;
    }
}
