class Solution {
    public String removeDuplicates(String s) {
       //optimal solution
       //Creates an empty StringBuilder.
       StringBuilder sb=new StringBuilder();
       //Traverses every character in the input string.
       for(char ch:s.toCharArray()){
        //get the current stack size
        int len=sb.length();
        //Stack is not empty.Current character equals the top character.
        if(len>0 && sb.charAt(len-1)==ch){
           // If both characters are equal, remove the top character.
            sb.deleteCharAt(len-1);
        }
        else{
           // If characters are different, push the current character onto the stack.
            sb.append(ch);
        }
       }
       //Converts the remaining stack into a string and returns it
       return sb.toString();
    }
}