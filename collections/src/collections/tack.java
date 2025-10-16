/*Simulate a simple Undo feature using Stack<String>. 

Push three actions: "Open File", "Edit File", "Save File". 

Pop the last action (undo). 

Peek at the current top action. 

Print the stack after each operation. 
*/

package collections;
import java.util.Stack; 
public class tack {
	public static void main(String[] args) {
		 Stack<String> s = new Stack<>(); 
		 s.push("Open file");
		 s.push("Edit File");
		 s.push("Save File");
		 System.out.println(s);
		 System.out.println(s.pop());
		 System.out.println(s);
		 System.out.println(s.peek());
		 System.out.println(s);
	}
	
}
