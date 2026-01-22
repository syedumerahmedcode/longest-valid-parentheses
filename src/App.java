public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given a string containing just the characters '(' and ')', return the length
         * of the longest valid (well-formed) parentheses .
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: s = "(()"
         * Output: 2
         * Explanation: The longest valid parentheses substring is "()".
         * 
         * Example 2:
         * 
         * Input: s = ")()())"
         * Output: 4
         * Explanation: The longest valid parentheses substring is "()()".
         * 
         * Example 3:
         * 
         * Input: s = ""
         * Output: 0
         * 
         */
        String s = ")()())";
        Solution solution = new Solution();
        int result = solution.longestValidParentheses(s);
        System.out.println("The given String is: " + s + " and the largest valid parentheses is: " + result);
    }
}
