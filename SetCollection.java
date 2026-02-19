 //Create a Set of numbers and print the value  only when it is odd number

import java.util.HashSet;
import java.util.Set;

public class SetCollection {

	public static void main(String[] args) {
		
       Set<Integer> od = new HashSet<Integer>();
       od.add(11);
       od.add(4);
       od.add(7);
       od.add(3);
       od.add(13);
       od.add(2);
       od.add(8);
       
       System.out.println("Odd Numbers:");
       
       for(int i:od) {
    	   if(i%2 !=0) {
    		   System.out.println(i);
    	   }
       }
       
	}

}
