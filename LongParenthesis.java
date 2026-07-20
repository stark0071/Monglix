import java.util.Stack;

public class LongParenthesis {
    
    public int longValidParenthesis(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        
        int maxLen = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (c == '(') {
                stack.push(i);
            } else {
                stack.pop();
                
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        
        return maxLen;
    }
    
    // quick sanity check
    public static void main(String[] args) {
        LongParenthesis paren = new LongParenthesis();
        
        System.out.println(paren.longValidParenthesis("(()"));        // 2
        System.out.println(paren.longValidParenthesis(")()())"));    // 4
        System.out.println(paren.longValidParenthesis(""));          // 0
        System.out.println(paren.longValidParenthesis("()(())"));    // 6
        System.out.println(paren.longValidParenthesis("((()))"));    // 6
        System.out.println(paren.longValidParenthesis(")()())()()(")); // 4
    }
}