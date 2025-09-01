import java.util.*;

public class Parentheses_Checker {
    // Function to check if parentheses are balanced
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        // Iterating every character
        for (char c : s.toCharArray()) {
            // If it's an opening bracket we push onto stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else { 
                // If it's a closing bracket we check stack
                if (stack.isEmpty()) return false; // no matching opening
                char top = stack.pop(); // take the last opening
                // Check if it matches correctly
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        // If stack is empty we return that everything has matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String str = "()[]{}";
        System.out.println(isBalanced(str) ? "Valid" : "Invalid");
    }
}
