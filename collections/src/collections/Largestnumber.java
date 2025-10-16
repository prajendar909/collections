/*Task 11: Find Second Largest Number 

Create an ArrayList<Integer> with random numbers [10, 40, 20, 50, 30]. 

Find second largest number without sorting. 

Hint: Keep track of max and secondMax. 
 */

package collections;

import java.util.ArrayList;

public class Largestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int max=0;
	int secondmax=0;
		ArrayList<Integer> numbers=new ArrayList<>();
		numbers.add(10);
		numbers.add(40);
		numbers.add(20);
		numbers.add(50);
		numbers.add(30);
		System.out.println(numbers);
		for(int i=0;i<numbers.size();i++) {
           if(  numbers.get(i)>max) {
        	   max=numbers.get(i);
           }
		
		}
		System.out.println("maximum numbers is:"+max);
		for(int i=0;i<numbers.size()-1;i++) {
			if(numbers.get(i)>numbers.get(i+1) ) {
				secondmax=numbers.get(i);
				if(secondmax!=max) {
			System.out.println("second max is:"+secondmax);
			}}
			}
		
		}
		
	}
		

	


