package collections;

import java.util.ArrayList;
import java.util.List;

	public class Listexample { 

	    public static void main(String[] args) { 

	        List<String> names = new ArrayList<>(); 
	        
	        names.add("Alice"); 

	        names.add("Bob"); 

	        names.add("Charlie"); 
	        names.add("       ");

	        names.add("Alice");  // Duplicate is allowed 

	 

	        System.out.println("List of names: " + names); 

	    } 

	} 

