package opps;
 
class Test25{
int id=45;
public void m1(){
	System.out.println("mi");
}
Test25() {
	System.out.println("Constructor");
}
{System.out.println("hello");}
}
public class Constroctor extends Test25 {
	 String name;
	 int num;
	 public Constroctor(int num,String name) {
		// super();
		this.name=name;
		this.num=num;
	}
	   
	   public void ma1(){
		   
		   super.m1();
		   System.out.println(super.id); 
		   System.out.println(this.name);
	    } 
	
	    public static void main (String[] args) 
	    { 
	        // this would invoke default constructor. 
	       Constroctor geek1 = new Constroctor(4,"ram"); 
	       geek1.ma1();
	        //System.out.println(geek1.name+" "+geek1.num); 
	       // System.out.println(geek1.id); 
	    } 
	} 
	