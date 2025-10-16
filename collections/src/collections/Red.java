
/*Create an ArrayList<String> with colors: ["Red","Blue","Green","Red","Yellow"]. 

Remove all occurrences of "Red" using Iterator. 

Print the list after removal.*/
 package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Red {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>colors=new ArrayList<>();
          colors.add("red");
          colors.add("blue");
          colors.add("green");
          colors.add("red");
          colors.add("yellow");   
          System.out.println(colors);
          Iterator<String>it=colors.iterator();
          while(it.hasNext()) {
        	  if(it.next().equals("red")) {
        		  it.remove();
        		 // System.out.println(colors);
        	  }
          }
                                                     /* for(int i=0;i<colors.size();i++) {
        	                                         if(colors.get(i)!="red") {
        		                                    System.out.print(colors.get(i)+""+ " "); 
        	                                         }
                                                       }*/
         System.out.println(colors); 
	}

}
