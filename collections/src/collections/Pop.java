package collections;
import java.util.Stack;
public class Pop {
	
	    public static void main(String[] args) {
	        String input = "(()())"; 
	        System.out.println(isBalanced(input));
	    }

	    public static boolean isBalanced(String str) {
	        Stack<Character> stack = new Stack<>();

	        for (char ch : str.toCharArray()) {
	            if (ch == '(') {
	                stack.push(ch);
	            } else if (ch == ')') {
	                if (stack.isEmpty()) {
	                    return false;                                                     // No matching '('
	                }
	                stack.pop();                                                              // Match found
	            }
	        }
	        return stack.isEmpty();                                         // If stack is empty, all parentheses matched
	    }
	}


