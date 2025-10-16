
/*sk 6: Binary Search 

Create an ArrayList<Integer> of numbers: 10, 30, 20, 50, 40. 

Sort the list. 

Use Collections.binarySearch() to find the position of 30. 

Print the result.*/ 




package collections;

import java.util.ArrayList;
import java.util.Collections;

public class Binarysearch {
	public static void main(String[] args) {
		ArrayList<Integer> numbers=new ArrayList<>();
		numbers.add(10);
		numbers.add(30);
		numbers.add(20);
		numbers.add(50);
		numbers.add(40);
		System.out.println("ceating an array list");
		System.out.println(numbers);
		System.out.println("after sorting the array list");
		numbers.sort(null);
		System.out.println(numbers);
		int position=Collections.binarySearch(numbers, 30);
		System.out.println("position of 30 after sorting is:" +position);
		
	}

}
