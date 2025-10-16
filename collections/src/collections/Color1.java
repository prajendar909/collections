package collections;


	import java.util.ArrayList;
	import java.util.ListIterator;

	public class Color1 {
	    public static void main(String[] args) {
	        ArrayList<String> colors = new ArrayList<>();
	        colors.add("Red");
	        colors.add("Green");
	        colors.add("Blue");
	        colors.add("Yellow");

	        System.out.println("Original list: " + colors);

	        ListIterator<String> it = colors.listIterator();
	        while (it.hasNext()) {
	            String color = it.next();

	            if (color.equals("Red")) {
	                it.set("Maroon");

	                // Add "Pink" after "Maroon"
	                it.add("Pink");
	            }
	        }

	        // List after forward traversal
	        System.out.println(colors);

	        // 2. Traverse backward and remove "Blue"
	        while (it.hasPrevious()) {
	            String color = it.previous();

	            if (color.equals("Blue")) {
	                it.remove();
	            }
	        }

	        // Final list
	        System.out.println( colors);
	    }
	}



