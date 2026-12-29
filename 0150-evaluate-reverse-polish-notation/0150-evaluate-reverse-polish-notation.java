class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String token=tokens[i];
            if( token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int b=stack.pop();
                int a=stack.pop();
                switch(token){
                        case "+":
                        stack.push(a+b);
                        break;
                        case "-":
                        stack.push(a-b);
                        break;
                        case "*":
                        stack.push(a*b);
                        break;
                        case "/":
                        stack.push(a/b);
                        break;
                }
            }
            else{
                stack.push(Integer.parseInt(token));
            }
            }
            int res=stack.pop();
            return res;
        }
    }
