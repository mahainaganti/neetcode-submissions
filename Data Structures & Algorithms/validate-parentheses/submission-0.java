class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
                continue;
            }
            if(!stack.isEmpty()){
                
                if(ch == ')' && stack.peek() == '(') {
                    stack.pop();
                    continue;
                }
                if(ch == ']' && stack.peek() == '[') {
                    stack.pop();
                    continue;
                }
                if(ch == '}' && stack.peek() == '{') {
                    stack.pop();
                    continue;
                }
            }
            return false;
        }
        if(!stack.isEmpty()){
            return false;
        }
        return true;
    }
}