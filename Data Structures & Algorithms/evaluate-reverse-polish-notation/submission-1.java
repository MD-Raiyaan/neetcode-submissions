class Solution {
    private boolean isOperator(String str){
        if(str.length()>1)return false;
        char op=str.charAt(0);
        return op=='+' || op=='-' || op=='*' || op=='/';
    }

    private int calculate(int a,int b,String str){
        char op=str.charAt(0);
        if(op=='+'){
            return a+b;
        }else if(op=='-'){
            return a-b;
        }else if(op=='*'){
            return a*b;
        }
        return a/b;
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
        for(String token:tokens){
            if(isOperator(token)){
                int b=st.pop();
                int a=st.pop();
                st.push(calculate(a,b,token));
            }else{
                st.push(Integer.parseInt(token));
            }
        }
        return st.peek();
    }
}