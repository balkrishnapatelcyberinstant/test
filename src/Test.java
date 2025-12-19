import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Test { 
	public static void main (String args[])
	{
		ArrayList l=new ArrayList<>();
		for(int i=0;i<10;i++){
        Random r=new Random();
        int low=10;
        int high=100;
        int result=r.nextInt(high-low)+low;
        System.out.println(result);
        l.add(result);
		}
		System.out.println(l);
		Collections.sort(l);
		System.out.println(l);
		
	}
}
