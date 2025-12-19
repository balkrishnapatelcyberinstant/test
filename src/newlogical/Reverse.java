package newlogical;

import java.util.Scanner;

public class Reverse {
	
		 
	    public static void main(String[] args) {
	       
	      /*  //System.out.println("Enter the string to be reversed");
	        //Scanner in = new Scanner(System.in);
	       //original = in.nextLine();
	       String arr= "letaPulaB";
	       char[] chars=arr.toCharArray();
	       for (int i =  chars.length-1;i>=0; i--) {
	    	   
			
		}
	       System.out.print(chars);*/
	    	String str="helo";
	    	StringBuilder str2=new StringBuilder();
	    	str2.append(str);
	    	str2=str2.reverse();
	    	System.out.println(str2);
	}

}
