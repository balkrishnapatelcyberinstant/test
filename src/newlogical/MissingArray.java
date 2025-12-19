package newlogical;

public class MissingArray {
	
	    int i; // global variables
	   String j;
	    String roll_no;

	    MissingArray(String roll_no, String j){
	        this.roll_no = roll_no;
	        this.j = j;
	        System.out.println(i+" "+roll_no);
	    }

	    MissingArray(int i){
System.out.println(i+" "+roll_no);
	    }

	   

	    public static void main(String[] args) {

	    	MissingArray s1 = new MissingArray("sdg", "Sudarshan");



	    }

	}