/*Create an ArrayList<String> to store 5 movie names. 

Perform the following operations: 

Insert a new movie at index 2. 

Replace the movie at index 3 with another name. 

Remove a movie by value. 

Print all movies using both for loop and enhanced for loop. 

Check if a particular movie exists in the list. */



package collections;

import java.util.ArrayList;

public class Movies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String>movies=new ArrayList<>();
        movies.add("F1");
        movies.add("F2");
        movies.add("F3");
        movies.add("F4");
        movies.add("F5");
        System.out.println(movies);
        movies.add(2,"F6");
        System.out.println(movies);
        movies.set(3,"F7");
        System.out.println(movies);
        movies.remove(0);
        System.out.println(movies);
        for(String str:movies) {
        	System.out.print(str+" ");
        }
        if(movies.contains("F7")) {
        	System.out.println("\n F7 movie exists in the list.");
        }
	}

}
