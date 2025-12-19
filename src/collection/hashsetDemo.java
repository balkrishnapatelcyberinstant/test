package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Vector;

public class hashsetDemo {
	public static void main(String args[]){
	    HashSet h=new HashSet();
		//LinkedHashSet h =new LinkedHashSet();
		//ArrayList h = new ArrayList();
		//LinkedList h = new LinkedList(); 
		//Vector h = new Vector(); 
		h.add(null);
		h.add("A");
		h.add("D");
		h.add("c");
		h.add("Z");
		h.add(null);
		h.add(10);
		//System.out.println(h.add("Z"));
	    System.out.println(h);	
	}

}
