/*Create two ArrayList<String>: list1 = ["A", "B", "C"], list2 = ["1", "2", "3", "4"]. 

Merge them alternately into a new list: ["A","1","B","2","C","3","4"]. */


package collections;

import java.util.ArrayList;

public class Mergedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 0;
		int j=0;
		ArrayList<String>list1=new ArrayList<>();
		list1.add("A");
		list1.add("B");
		list1.add("C");
		System.out.println(list1);
		ArrayList<String>list2=new ArrayList<>();
		list2.add("1");
		list2.add("2");
		list2.add("3");
       System.out.println(list2);
       ArrayList<String> mergedList = new ArrayList<>();
       
       while (i < list1.size() && j < list2.size()) {
           mergedList.add(list1.get(i++));
          mergedList.add(list2.get(j++));
      }
       System.out.println(mergedList);
       
	}
}
