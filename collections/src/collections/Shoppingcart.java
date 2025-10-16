/*Create a Shopping Cart using LinkedList<String>. 

Add items at the beginning and end of the list. 

Remove the first and last items. 

Print the first and last items without removing them. 

Finally, print the list after each operation. 

*/

package collections;

import java.util.LinkedList;

public class Shoppingcart {
public static void main(String[] args) {
	LinkedList<String> Shoppingcart=new LinkedList<>();
	Shoppingcart.add("shirt");
	Shoppingcart.add("pant");
	Shoppingcart.add("shoes");
	Shoppingcart.addFirst("cap");
	Shoppingcart.addLast("socks");
	System.out.println("Shopping cart after adding  first and last items");
	System.out.println(Shoppingcart);
	//System.out.println(Shoppingcart.get(0));
	//System.out.println(Shoppingcart.get(Shoppingcart.size()-1));
	Shoppingcart.remove(0);
	Shoppingcart.remove(Shoppingcart.size()-1);
	System.out.println("Shopping cart after removing the first and last. items");
	System.out.println(Shoppingcart);
}
}
