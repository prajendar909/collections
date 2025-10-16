
/*Traverse the list forward using ListIterator. 

While traversing, if you find "Red", replace it with "Maroon" and add "Pink" after it. 

Traverse backward and remove "Blue" if it exists. 

Print the list at the end.*/

 package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Color {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    ArrayList<String>color=new ArrayList<>();
    color.add(" yellow");
    color.add("pink");
    color.add("red");
    color.add("white");
    color.add("blue");
    System.out.println(color);
    ListIterator<String> it=color.listIterator();
    while(it.hasNext()) {
    	String colors=it.next();
    	if(colors.equals("red")) {
    		it.set("maroon");
    		it.add("pink");
    	}
    }
    
    while (it.hasPrevious()) {
        String colors = it.previous();

        if (colors.equals("Blue")) {
            it.remove();
        }
    }
    System.out.println(color);
	}	
}
