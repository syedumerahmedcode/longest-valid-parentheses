import java.util.Stack;

public class Solution {
    public int longestValidParentheses(String s) {
        /**
         * We have the following conditionsd:
         * 1) Closing bracket must have an opening bracket before it.
         * 2) Opening bracket should have a closing bracket done the line.
         * 3) Current valid parentheses may not be the longest valid parentheses
         * 
         * We use stack and two variables : current length and maximum length
         * We have a base position which is updated during the iteration of the
         * given string.
         * Current length is: index-stack.peek()
         */

        /**
         * initializing variables
         */
        int maxLength = 0;
        Stack<Integer> stack = new Stack<>();
        /**
         * Base for the next valid substring
         */
        stack.push(-1);
        /**
         * iterate through
         */
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                /**
                 * Push the index of '(' on the stack
                 */
                stack.push(i);
            } else {
                /**
                 * pop the top of stack
                 */
                stack.pop();
                if (stack.isEmpty()) {
                    /**
                     * If the stack is empty,push the current index as the base for the next valid
                     * substring
                     */
                    stack.push(i);
                } else {
                    /**
                     * calculate the length of the cuirrent valid substring
                     */
                    int currentLength = i - stack.peek();
                    maxLength = Math.max(maxLength, currentLength);
                }
            }
        }
        return maxLength;

    }
}
