/*Task 3: Vector – Student Roll Numbers 

Use a Vector<Integer> to store roll numbers of students. 

Add 5 roll numbers. 

Insert a new roll number at index 1. 

Remove one roll number. 

Print roll numbers using an Iterator. 

Shape*/ 



package collections;

import java.util.Vector;

public class Rollnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Integer> rollnumber=new Vector<>();
		rollnumber.add(1);
		rollnumber.add(2);
		rollnumber.add(3);
		rollnumber.add(4);
		rollnumber.add(5);
		System.out.println(rollnumber);
		rollnumber.set(1, 6);
		System.out.println(rollnumber);
		rollnumber.remove(4);
		System.out.println(rollnumber);
		for(int i=0; i<rollnumber.size();i++) {
			System.out.print(rollnumber.get(i) + ",");
		}
		
	}

}
