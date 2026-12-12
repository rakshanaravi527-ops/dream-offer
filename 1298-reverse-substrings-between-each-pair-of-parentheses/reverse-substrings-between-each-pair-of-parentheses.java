import java.util.*;

class Solution {
    public String reverseParentheses(String s) {
        Deque<StringBuilder> stack = new ArrayDeque<>();
        StringBuilder curr = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(curr);
                curr = new StringBuilder();
            } else if (c == ')') {
                curr.reverse();
                StringBuilder outer = stack.pop();
                outer.append(curr);
                curr = outer;
            } else {
                curr.append(c);
            }
        }

        return curr.toString();
    }
}