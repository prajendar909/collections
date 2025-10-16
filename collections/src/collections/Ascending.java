/*Create an ArrayList<String> of fruits: ["Mango", "Banana", "Apple", "Orange"]. 

Sort the list in ascending order using Collections.sort(). 

Sort the list in descending order using a Comparator (lambda expression). */

package collections;

import java.util.ArrayList;
import java.util.Collections;

public class Ascending {
	public static void main(String[] args) {
		ArrayList<String> fruits=new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Apple");
		fruits.add("Orange");
		System.out.println(fruits);
		Collections.sort(fruits);
		System.out.println(fruits);
		//System.out.print("[");
		for(int i=fruits.size()-1;i>=0;i--) {
			System.out.print(fruits.get(i)+" ");
		}
		//System.out.print("]");
	}

}
