class Solution {
    public String decodeString(String s) {
        //optimal solution
        //using two stacks
        Stack<Integer>countStack=new Stack<>();
        Stack<StringBuilder>stringStack=new Stack<>();
        StringBuilder currentString = new StringBuilder();
        int k = 0;

        for (char ch : s.toCharArray()) {

            // If character is a digit
            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
            }

            // If opening bracket
            else if (ch == '[') {
                countStack.push(k);
                stringStack.push(currentString);

                currentString = new StringBuilder();
                k = 0;
            }

            // If closing bracket
            else if (ch == ']') {

                int count = countStack.pop();
                StringBuilder previousString = stringStack.pop();

                for (int i = 0; i < count; i++) {
                    previousString.append(currentString);
                }

                currentString = previousString;
            }

            // If lowercase character
            else {
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}