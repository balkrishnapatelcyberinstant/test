package collection;

import java.util.*;

class TreeSetDemo1{
	public static void main(String[] args) {
		
		String str = "kkkkkkllllll";
		    char toCheck= 'k';
		    int count = 0;

		    for (char c: str.toCharArray()) {
		  
		        if (c == toCheck) {
		            count++;
		        }
		    }
		    System.out.println(count);
			
		}
	}
	