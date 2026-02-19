//1. Create a List of Strings with student names and print it in sorted order

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ListCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        List<String> sor= new ArrayList<String>();
        sor.add("Suga");
        sor.add("Dex");
        sor.add("Jhope");
        sor.add("Namjoon");
        sor.add("Jimin");
        
        Collections.sort(sor);
        
		 Iterator<String> i= sor.iterator();
		  System.out.println("Student Names:");
		  while(i.hasNext()) {
			  
			  System.out.println(i.next());
			  }
		 
	}

}
