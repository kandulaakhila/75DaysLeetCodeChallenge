class Solution {
    public String decodeString(String s) {
        //optimal solution
        Stack<Character>stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch!=']'){
                stack.push(ch);
            }
            else{
                // Step 1: Extract substring
                StringBuilder str=new StringBuilder();
                while(stack.peek()!='['){
                    str.insert(0,stack.pop());
                }
                // Step 2: Remove '['
                stack.pop();

                // Step 3: Extract repetition number
                StringBuilder num=new StringBuilder();
                while(!stack.isEmpty() && Character.isDigit(stack.peek())){
                    num.insert(0,stack.pop());
                }
                int repeat=Integer.parseInt(num.toString());
                 // Step 4: Repeat the substring
                StringBuilder repeated=new StringBuilder();
                for(int i=0;i<repeat;i++){
                    repeated.append(str);
                }
                // Step 5: Push decoded characters
                for(char c:repeated.toString().toCharArray()){
stack.push(c);
                }            
        }
        }
         // Step 6: Construct final answer
        StringBuilder result=new StringBuilder();
        while(!stack.isEmpty()){
            result.insert(0,stack.pop());
        }
        return result.toString();
    }
}