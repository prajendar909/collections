package collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Listexample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      LinkedList<String> names=new LinkedList<>();
       names.add("alie");
       names.add("allie");
       names.add("alie");
       names.add(1,"hi");
      names. set(2,"hello");
      names.remove(0);
     boolean p= names.contains("hi");
      String s= names.get(0);
      System.out.println(names);
      System.out.println(s);
      System.out.println(p);
	}
 
}
