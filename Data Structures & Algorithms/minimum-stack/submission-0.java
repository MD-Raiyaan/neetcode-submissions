class MinStack {

    record Element(Integer num,Integer min){}
    Stack<Element>st;
    
    public MinStack() {
        st=new Stack<Element>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push(new Element(val,val));
        }else{
            st.push(new Element(val,Math.min(val,st.peek().min())));
        }
    }
    
    public void pop() {
        if(!st.isEmpty()){
            st.pop();
        }
    }
    
    public int top() {
        if(!st.isEmpty()){
            return st.peek().num();
        }
        return -1;
    }
    
    public int getMin() {
        if(!st.isEmpty()){
            return st.peek().min();
        }
        return -1;
    }
}
