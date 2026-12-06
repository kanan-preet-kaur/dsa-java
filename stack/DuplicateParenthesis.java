import java.util.*;

public class DuplicateParenthesis {
    public static void main(String[] args) {

        String s = "((a+b))"; // true
        String s1 = "(a+b)+(c+d)"; // false
        String s2 = "((a+b)+(c+d))"; // false
        System.out.println(hasDuplicateParentheses("a+()"));            // false
        System.out.println(hasDuplicateParentheses("[{(a+b)}]"));       // false
        System.out.println(hasDuplicateParentheses("{((a+b))}"));       // true

        System.out.println(hasDuplicateParentheses(s));
        System.out.println(hasDuplicateParentheses(s1));
        System.out.println(hasDuplicateParentheses(s2));
    }

    /**
     * Checks whether a String contains duplicate (redundant) brackets
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     * 
     * @param s The string to be checked for duplicates
     * @return true if duplicate parenthesis exists else false
     */
    public static boolean hasDuplicateParentheses(String s) {
        if (s.length() < 4) {
            return false;
        }
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            // opening brackets, operands and operators
            if (curr != '}' && curr != ']' && curr != ')') {
                st.push(curr);
            } else {
                // closing brackets
                int count = 0;
                while (!((curr == '}' && st.peek() == '{') || (curr == ']' && st.peek() == '[')
                        || (curr == ')' && st.peek() == '('))) {
                    st.pop();
                    count++;
                }
                if (count < 1) {
                    return true;
                } else {
                    st.pop();
                }
            }
        }
        return false;
    }
}
